/*
 * SISTEMA DE CERTIFICADOS DE POSESIÓN
 * JavaScript principal — Bootstrap 5 (con soporte híbrido API Server + LocalStorage)
 */

const API_URL = window.APP_CONFIG?.API_BASE_URL || ((window.location.protocol.startsWith('http') && window.location.port === '8080')
    ? `${window.location.origin}/api`
    : 'http://localhost:8080/api');

let editandoId = null;
let eliminandoId = null;
let logoBase64 = null;
let logoArchivoSeleccionado = null;
let logoPersistente = null;
let deleteModalInstance = null;
const PARRAFO_CIERRE_DEFAULT = 'SE EXPIDE EL PRESENTE CERTIFICADO DE POSESIÓN A SOLICITUD DEL INTERESADO Y PARA LOS FINES QUE CONSIDERE CONVENIENTE.';

// ── Helpers LocalStorage Fallback ──────────────
function getLocalCertificados() {
    try {
        return JSON.parse(localStorage.getItem('sys_certificados') || '[]');
    } catch (e) {
        return [];
    }
}

function saveLocalCertificados(list) {
    localStorage.setItem('sys_certificados', JSON.stringify(list));
}

function apiBaseUrl() {
    return API_URL.replace(/\/api$/, '');
}

function resolverLogoSrc(src) {
    if (!src) return '';
    if (src.startsWith('data:') || src.startsWith('http')) return src;
    if (src.startsWith('/')) return apiBaseUrl() + src;
    return src;
}

// ── Navegación ──────────────────────────────────
function navigateTo(pagina) {
    document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
    document.querySelectorAll('.btn-nav').forEach(n => n.classList.remove('active'));

    document.getElementById(`page-${pagina}`).classList.add('active');
    const navBtn = document.getElementById(`nav-${pagina}`);
    if (navBtn) navBtn.classList.add('active');

    if (pagina === 'historial') {
        cargarHistorial();
    }
}

// ── Fecha por defecto (hoy) ─────────────────────
function setFechaHoy() {
    const hoy = new Date();
    const yyyy = hoy.getFullYear();
    const mm = String(hoy.getMonth() + 1).padStart(2, '0');
    const dd = String(hoy.getDate()).padStart(2, '0');
    document.getElementById('fecha').value = `${yyyy}-${mm}-${dd}`;
}

// ── Notificaciones Toast Bootstrap ─────────────
function showToast(mensaje, tipo = 'success') {
    const container = document.getElementById('toastContainer');
    if (!container) return;
    const id = 'toast_' + Date.now();

    const bgClass = tipo === 'success' ? 'bg-success'
                  : tipo === 'error'   ? 'bg-danger'
                  : 'bg-secondary';

    container.insertAdjacentHTML('beforeend', `
        <div id="${id}" class="toast align-items-center text-white ${bgClass} border-0 show" role="alert">
            <div class="d-flex">
                <div class="toast-body" style="font-size:0.85rem;">${mensaje}</div>
                <button type="button" class="btn-close btn-close-white me-2 m-auto"
                        onclick="document.getElementById('${id}').remove()"></button>
            </div>
        </div>
    `);

    setTimeout(() => {
        const el = document.getElementById(id);
        if (el) el.remove();
    }, 3500);
}

// ── Cálculo automático de área ─────────────────
function calcularArea() {
    const largoVal = parseFloat(document.getElementById('largo').value);
    const anchoVal = parseFloat(document.getElementById('ancho').value);
    const areaInput = document.getElementById('area');
    const medidasInput = document.getElementById('medidasTexto');

    if (!isNaN(largoVal) && !isNaN(anchoVal) && largoVal > 0 && anchoVal > 0) {
        const areaTotal = (largoVal * anchoVal).toFixed(2);
        areaInput.value = `${areaTotal} M²`;
        medidasInput.value = `${largoVal} X ${anchoVal} METROS`;
    }
}

function restaurarLargoAnchoDesdeMedidas(medidasTexto) {
    const match = String(medidasTexto || '').match(/(\d+(?:[.,]\d+)?)\s*[xX]\s*(\d+(?:[.,]\d+)?)/);
    if (!match) return;

    document.getElementById('largo').value = match[1].replace(',', '.');
    document.getElementById('ancho').value = match[2].replace(',', '.');
}

// ── Logo adaptable ─────────────────────────────
function previewLogo(event) {
    const file = event.target.files[0];
    if (!file) return;

    logoArchivoSeleccionado = file;

    const reader = new FileReader();
    reader.onload = function (e) {
        logoBase64 = e.target.result;
        const img = document.getElementById('logoPreviewImg');
        img.src = logoBase64;
        img.style.display = 'block';
        actualizarPreview();
    };
    reader.readAsDataURL(file);
}

async function subirLogoSiCorresponde() {
    if (!logoArchivoSeleccionado) return;

    const formData = new FormData();
    formData.append('archivo', logoArchivoSeleccionado);

    try {
        const response = await fetch(`${API_URL}/upload/logo`, {
            method: 'POST',
            body: formData
        });

        if (response.ok) {
            const data = await response.json();
            logoPersistente = data.url || logoPersistente;
            logoBase64 = logoPersistente || logoBase64;
            logoArchivoSeleccionado = null;
        }
    } catch (error) {
        console.warn('No se pudo subir el logo. Se mantiene solo en la vista previa local:', error);
    }
}

function getFirmasSeleccionadas() {
    return Array.from(document.querySelectorAll('.firma-entidad-check:checked'))
        .map(chk => chk.value);
}

function setFirmasSeleccionadas(firmas) {
    const seleccionadas = String(firmas || '')
        .split(',')
        .map(v => v.trim().toUpperCase())
        .filter(Boolean);

    document.querySelectorAll('.firma-entidad-check').forEach(chk => {
        chk.checked = seleccionadas.includes(chk.value);
    });
}

function renderFirmasCertificado(firmas) {
    const contenedor = document.getElementById('certFirmas');
    if (!contenedor) return;

    if (!firmas.length) {
        contenedor.innerHTML = '<div class="a4-signatures-empty"></div>';
        return;
    }

    const rows = [];
    for (let i = 0; i < firmas.length; i += 2) {
        rows.push(firmas.slice(i, i + 2));
    }

    contenedor.innerHTML = rows.map(row => `
        <div class="a4-sig-row ${row.length === 1 ? 'a4-sig-row-single' : ''}">
            ${row.map(firma => `
                <div class="a4-sig-item">
                    <div class="a4-sig-stamp-space"></div>
                    <div class="a4-sig-line">___________________________</div>
                    <div class="a4-sig-role">${firma}</div>
                </div>
            `).join('')}
        </div>
    `).join('');
}

// ── Formatear fecha en español ─────────────────
function formatearFecha(fechaStr) {
    if (!fechaStr) return '';
    const meses = [
        'ENERO', 'FEBRERO', 'MARZO', 'ABRIL', 'MAYO', 'JUNIO',
        'JULIO', 'AGOSTO', 'SEPTIEMBRE', 'OCTUBRE', 'NOVIEMBRE', 'DICIEMBRE'
    ];
    const partes = fechaStr.split('-');
    if (partes.length < 3) return fechaStr;
    const dia = parseInt(partes[2]);
    const mes = meses[parseInt(partes[1]) - 1];
    const anio = partes[0];
    return `${dia} DE ${mes} DEL ${anio}`;
}

// ── Construir URL de verificación para el QR ────
function construirTextoQr(orgNombre, correlativo, nombre, dni, sector, manzana, lote, area, lugar, fecha) {
    const codigoQr = (correlativo || document.getElementById('certCodigo').textContent || '013681').trim();
    const frontendBaseUrl = window.APP_CONFIG?.FRONTEND_BASE_URL ||
        (window.location.protocol.startsWith('http') ? window.location.origin : 'http://localhost:8080');
    return `${frontendBaseUrl}/verificar.html?codigo=${encodeURIComponent(codigoQr)}`;
}

// ── Vista previa A4 ────────────────────────────
function actualizarPreview() {
    const completar = '[COMPLETAR]';
    const instNombre    = document.getElementById('instNombre').value.trim();
    const instPartida   = document.getElementById('instPartida').value.trim();
    const instDireccion = document.getElementById('instDireccion').value.trim();

    const orgNombre = instNombre || completar;

    document.getElementById('certInstNombre').textContent = orgNombre.toUpperCase();
    document.getElementById('certInstRefHeader').textContent = orgNombre.toUpperCase();

    const correlativo = document.getElementById('correlativo').value.trim();
    const correlativoBox = document.getElementById('certCorrelativoBox');
    const correlativoSpan = document.getElementById('certCorrelativo');
    if (correlativo) {
        correlativoSpan.textContent = correlativo;
        correlativoBox.style.display = 'block';
    } else {
        correlativoBox.style.display = 'none';
    }

    document.getElementById('certInstPartida').innerHTML = instPartida
        ? instPartida.replace(/\n/g, '<br>')
        : completar;

    const certLogoBox = document.getElementById('certLogoBox');
    const certLogo    = document.getElementById('certLogo');
    if (logoBase64) {
        certLogo.src = resolverLogoSrc(logoBase64);
        certLogoBox.style.display = 'flex';
    } else {
        certLogoBox.style.display = 'none';
    }

    const nombre       = document.getElementById('nombreCompleto').value.trim();
    const dni          = document.getElementById('dni').value.trim();
    const tipoTerreno  = document.getElementById('tipoTerreno').value.trim();
    const medidasTexto = document.getElementById('medidasTexto').value.trim();
    const area         = document.getElementById('area').value.trim();
    const sector       = document.getElementById('sector').value.trim();
    const manzana      = document.getElementById('manzana').value.trim();
    const lote         = document.getElementById('lote').value.trim();
    const lugar        = document.getElementById('lugar').value.trim();

    document.getElementById('certNombre').textContent =
        nombre ? nombre.toUpperCase() : completar;
    document.getElementById('certDni').textContent =
        dni || completar;

    document.getElementById('certTipoTerreno').textContent =
        tipoTerreno ? tipoTerreno.toUpperCase() : completar;
    document.getElementById('certMedidas').textContent =
        medidasTexto ? medidasTexto.toUpperCase() : completar;
    document.getElementById('certArea').textContent =
        area ? area.toUpperCase() : completar;

    document.getElementById('certSector').textContent =
        sector ? sector.toUpperCase() : completar;
    document.getElementById('certManzana').textContent =
        manzana ? manzana.toUpperCase() : completar;
    document.getElementById('certLote').textContent =
        lote ? lote.toUpperCase() : completar;
    document.getElementById('certLugar').textContent =
        lugar ? lugar.toUpperCase() : completar;

    const obs = document.getElementById('observaciones').value.trim();
    document.getElementById('certObservaciones').textContent = obs
        ? obs.toUpperCase()
        : PARRAFO_CIERRE_DEFAULT;

    const fecha = document.getElementById('fecha').value;
    document.getElementById('certFechaLugar').textContent =
        fecha ? formatearFecha(fecha) : completar;

    document.getElementById('certPie').textContent =
        instDireccion || completar;

    const textoQr = construirTextoQr(orgNombre, correlativo, nombre, dni, sector, manzana, lote, area, lugar, fecha);
    document.getElementById('certQr').src =
        'https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=' + encodeURIComponent(textoQr);

    renderFirmasCertificado(getFirmasSeleccionadas());
}

// ── Recopilar datos del formulario ─────────────
function recopilarDatos() {
    return {
        correlativo:          document.getElementById('correlativo').value,
        institucionNombre:    document.getElementById('instNombre').value,
        institucionPartida:   document.getElementById('instPartida').value,
        institucionDireccion: document.getElementById('instDireccion').value,
        nombreCompleto:       document.getElementById('nombreCompleto').value,
        dni:                  document.getElementById('dni').value,
        tipoTerreno:          document.getElementById('tipoTerreno').value,
        medidasTexto:         document.getElementById('medidasTexto').value,
        sector:               document.getElementById('sector').value,
        manzana:              document.getElementById('manzana').value,
        lote:                 document.getElementById('lote').value,
        area:                 document.getElementById('area').value,
        observaciones:        document.getElementById('observaciones').value,
        lugar:                document.getElementById('lugar').value,
        fechaCertificado:     document.getElementById('fecha').value,
        institucionLogoUrl:   logoPersistente || '',
        firmasEntidades:      getFirmasSeleccionadas().join(','),
        marcaAgua:            false
    };
}

// ── Validar campos obligatorios ────────────────
function validarFormulario() {
    const nombre = document.getElementById('nombreCompleto').value.trim();
    const dni    = document.getElementById('dni').value.trim();

    if (!nombre) {
        showToast('Ingrese el nombre completo del comunero o posesionario.', 'error');
        document.getElementById('nombreCompleto').focus();
        return false;
    }
    if (!dni) {
        showToast('Ingrese el DNI del comunero o posesionario.', 'error');
        document.getElementById('dni').focus();
        return false;
    }
    return true;
}

// ── Guardar certificado ────────────────────────
async function guardarCertificado() {
    if (!validarFormulario()) return;

    const btn = document.getElementById('btnGuardar');
    btn.disabled = true;
    btn.textContent = 'Guardando...';

    await subirLogoSiCorresponde();
    const datos = recopilarDatos();
    const datosLocales = {
        ...datos,
        institucionLogoUrl: logoBase64 || datos.institucionLogoUrl
    };

    let guardadoExitoso = false;
    let certificadoFinal = null;

    // 1. Intentar Backend
    try {
        let response;
        if (editandoId) {
            response = await fetch(`${API_URL}/certificados/${editandoId}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(datos)
            });
        } else {
            response = await fetch(`${API_URL}/certificados`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(datos)
            });
        }

        if (response.ok) {
            certificadoFinal = await response.json();
            guardadoExitoso = true;
        } else {
            console.warn('Backend respondió error:', response.status);
        }
    } catch (error) {
        console.warn('No se pudo conectar al servidor backend. Usando guardado local:', error);
    }

    // 2. Fallback Local Storage si el backend no respondió
    if (!guardadoExitoso) {
        const locales = getLocalCertificados();
        if (editandoId) {
            const idx = locales.findIndex(c => c.id == editandoId);
            const codigoExistente = idx >= 0 ? locales[idx].codigo : (datos.correlativo || 'CERT-' + Date.now());
            certificadoFinal = {
                id: editandoId,
                codigo: codigoExistente,
                ...datos,
                ...datosLocales,
                qrUrl: construirTextoQr(datos.institucionNombre, datos.correlativo, datos.nombreCompleto, datos.dni, datos.sector, datos.manzana, datos.lote, datos.area, datos.lugar, datos.fechaCertificado)
            };
            if (idx >= 0) locales[idx] = certificadoFinal;
            else locales.push(certificadoFinal);
        } else {
            const nuevoId = Date.now();
            const nuevoCodigo = datos.correlativo || ('CERT-' + String(locales.length + 1).padStart(6, '0'));
            certificadoFinal = {
                id: nuevoId,
                codigo: nuevoCodigo,
                ...datosLocales,
                qrUrl: construirTextoQr(datos.institucionNombre, datos.correlativo, datos.nombreCompleto, datos.dni, datos.sector, datos.manzana, datos.lote, datos.area, datos.lugar, datos.fechaCertificado)
            };
            locales.push(certificadoFinal);
        }
        saveLocalCertificados(locales);
    }

    // 3. Actualizar UI
    if (certificadoFinal) {
        if (certificadoFinal.qrUrl) {
            document.getElementById('certQr').src =
                'https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=' +
                encodeURIComponent(certificadoFinal.qrUrl);
        }
        document.getElementById('certCodigo').textContent = certificadoFinal.codigo;
        actualizarPreview();

        showToast(editandoId
            ? `Certificado ${certificadoFinal.codigo} actualizado correctamente.`
            : `Certificado ${certificadoFinal.codigo} guardado exitosamente.`
        );

        editandoId = certificadoFinal.id;
    }

    btn.disabled = false;
    btn.textContent = 'Guardar Certificado';
}

// ── Obtener referencia a jsPDF ──────────────────
function getJsPDF() {
    if (typeof window.jspdf !== 'undefined') {
        if (typeof window.jspdf.jsPDF === 'function') return window.jspdf.jsPDF;
        if (typeof window.jspdf === 'function') return window.jspdf;
    }
    if (typeof window.jsPDF === 'function') return window.jsPDF;
    if (typeof jsPDF === 'function') return jsPDF;
    return null;
}

// ── Cargar librerías dinámicamente si falló CDN ──
async function asegurarLibreriasPDF() {
    if (!getJsPDF()) {
        await new Promise((resolve) => {
            const script = document.createElement('script');
            script.src = 'https://cdn.jsdelivr.net/npm/jspdf@2.5.1/dist/jspdf.umd.min.js';
            script.onload = resolve;
            script.onerror = resolve;
            document.head.appendChild(script);
        });
    }
    if (typeof window.html2canvas === 'undefined') {
        await new Promise((resolve) => {
            const script = document.createElement('script');
            script.src = 'https://cdn.jsdelivr.net/npm/html2canvas@1.4.1/dist/html2canvas.min.js';
            script.onload = resolve;
            script.onerror = resolve;
            document.head.appendChild(script);
        });
    }
}

// ── Descargar PDF A4 ───────────────────────────
async function descargarPDF() {
    const preview = document.getElementById('certificatePreview');
    if (!preview) {
        showToast('Error: No se encontró la vista previa.', 'error');
        return;
    }

    showToast('Generando PDF, por favor espere...', 'info');

    await asegurarLibreriasPDF();

    const JsPDFClass = getJsPDF();
    if (!JsPDFClass) {
        alert('No se pudo cargar la librería jsPDF. Verifique su conexión a internet.');
        showToast('Error: jsPDF no disponible.', 'error');
        return;
    }

    if (typeof window.html2canvas === 'undefined') {
        alert('No se pudo cargar la librería html2canvas. Verifique su conexión a internet.');
        showToast('Error: html2canvas no disponible.', 'error');
        return;
    }

    try {
        const canvas = await html2canvas(preview, {
            scale: 2,
            useCORS: true,
            allowTaint: true,
            logging: false
        });

        const pdf = new JsPDFClass('p', 'mm', 'a4');
        const imgData = canvas.toDataURL('image/jpeg', 0.98);
        pdf.addImage(imgData, 'JPEG', 0, 0, 210, 297);

        const nombreInput = document.getElementById('nombreCompleto');
        const nombre = nombreInput && nombreInput.value.trim() ? nombreInput.value.trim() : 'Posesionario';
        const codigoEl = document.getElementById('certCodigo');
        const codigo = codigoEl && codigoEl.textContent.trim() ? codigoEl.textContent.trim() : '013681';

        const fileName = `Certificado_Posesion_${codigo}_${nombre.replace(/\s+/g, '_')}.pdf`;
        pdf.save(fileName);

        showToast('¡PDF descargado exitosamente!');
    } catch (error) {
        console.error('Error al generar PDF:', error);
        alert('No se pudo generar el PDF: ' + (error.message || error));
        showToast('Error al generar el PDF', 'error');
    }
}

// ── Limpiar formulario ─────────────────────────
function limpiarFormulario() {
    editandoId = null;
    logoBase64 = null;
    logoArchivoSeleccionado = null;
    logoPersistente = null;

    const campos = [
        'correlativo',
        'instNombre', 'instPartida', 'instDireccion',
        'nombreCompleto', 'dni', 'tipoTerreno',
        'largo', 'ancho', 'area', 'medidasTexto',
        'sector', 'manzana', 'lote', 'lugar'
    ];
    campos.forEach(id => {
        const el = document.getElementById(id);
        if (el) el.value = '';
    });

    document.getElementById('logoPreviewImg').style.display = 'none';
    document.getElementById('instLogo').value = '';
    document.getElementById('certCodigo').textContent = '';
    document.getElementById('observaciones').value = PARRAFO_CIERRE_DEFAULT;
    setFirmasSeleccionadas('');

    document.getElementById('fecha').value = '';
    actualizarPreview();

    showToast('Formulario limpiado.', 'info');
}

// ── Historial ──────────────────────────────────
async function cargarHistorial() {
    const tbody = document.getElementById('historialBody');
    tbody.innerHTML = `<tr><td colspan="5" class="text-center text-muted py-4">Cargando...</td></tr>`;

    let certificados = [];

    try {
        const response = await fetch(`${API_URL}/certificados`);
        if (response.ok) {
            certificados = await response.json();
        }
    } catch (error) {
        console.warn('Servidor backend offline. Cargando certificados locales.');
    }

    if (certificados.length === 0) {
        certificados = getLocalCertificados();
    }

    renderizarHistorial(certificados);
}

// ── Buscar ─────────────────────────────────────
async function buscarCertificados() {
    const termino = document.getElementById('searchInput').value.trim().toLowerCase();

    if (!termino) {
        cargarHistorial();
        return;
    }

    let certificados = [];
    try {
        const response = await fetch(`${API_URL}/certificados/buscar?termino=${encodeURIComponent(termino)}`);
        if (response.ok) {
            certificados = await response.json();
        }
    } catch (e) {}

    if (certificados.length === 0) {
        const locales = getLocalCertificados();
        certificados = locales.filter(c =>
            (c.nombreCompleto && c.nombreCompleto.toLowerCase().includes(termino)) ||
            (c.dni && c.dni.includes(termino)) ||
            (c.codigo && c.codigo.toLowerCase().includes(termino))
        );
    }

    renderizarHistorial(certificados);
}

// ── Renderizar tabla historial ─────────────────
function renderizarHistorial(certificados) {
    const tbody = document.getElementById('historialBody');

    if (!certificados || certificados.length === 0) {
        tbody.innerHTML = `<tr><td colspan="5" class="text-center text-muted py-4">No se encontraron certificados.</td></tr>`;
        return;
    }

    tbody.innerHTML = certificados.map(cert => {
        return `
        <tr>
            <td><strong>${cert.codigo}</strong></td>
            <td>${cert.nombreCompleto}</td>
            <td>${cert.dni}</td>
            <td>${cert.fechaCertificado || '—'}</td>
            <td>
                <div class="d-flex gap-1">
                    <button class="btn btn-sm btn-outline-primary" onclick="editarCertificado(${cert.id})">
                        Editar
                    </button>
                    <button class="btn btn-sm btn-outline-danger" onclick="abrirModalEliminar(${cert.id})">
                        Eliminar
                    </button>
                </div>
            </td>
        </tr>
    `;
    }).join('');
}

// ── Editar certificado ─────────────────────────
async function editarCertificado(id) {
    let cert = null;

    try {
        const response = await fetch(`${API_URL}/certificados/${id}`);
        if (response.ok) cert = await response.json();
    } catch (e) {}

    if (!cert) {
        const locales = getLocalCertificados();
        cert = locales.find(c => c.id == id);
    }

    if (!cert) {
        showToast('Error al cargar el certificado para editar.', 'error');
        return;
    }

    editandoId = cert.id;
    logoArchivoSeleccionado = null;
    logoPersistente = cert.institucionLogoUrl || null;
    logoBase64 = logoPersistente;

    document.getElementById('correlativo').value    = cert.correlativo || '';
    document.getElementById('instNombre').value     = cert.institucionNombre || '';
    document.getElementById('instPartida').value    = cert.institucionPartida || '';
    document.getElementById('instDireccion').value  = cert.institucionDireccion || '';
    document.getElementById('nombreCompleto').value = cert.nombreCompleto || '';
    document.getElementById('dni').value            = cert.dni || '';
    document.getElementById('tipoTerreno').value    = cert.tipoTerreno || '';
    document.getElementById('medidasTexto').value   = cert.medidasTexto || '';
    restaurarLargoAnchoDesdeMedidas(cert.medidasTexto);
    document.getElementById('sector').value         = cert.sector || '';
    document.getElementById('manzana').value        = cert.manzana || '';
    document.getElementById('lote').value           = cert.lote || '';
    document.getElementById('area').value           = cert.area || '';
    document.getElementById('observaciones').value  = cert.observaciones || '';
    document.getElementById('lugar').value          = cert.lugar || '';
    setFirmasSeleccionadas(cert.firmasEntidades || '');

    const logoPreview = document.getElementById('logoPreviewImg');
    if (logoPersistente) {
        logoPreview.src = resolverLogoSrc(logoPersistente);
        logoPreview.style.display = 'block';
    } else {
        logoPreview.removeAttribute('src');
        logoPreview.style.display = 'none';
    }
    document.getElementById('instLogo').value = '';

    if (cert.fechaCertificado) {
        const partes = cert.fechaCertificado.split('/');
        if (partes.length === 3) {
            document.getElementById('fecha').value = `${partes[2]}-${partes[1]}-${partes[0]}`;
        } else {
            document.getElementById('fecha').value = cert.fechaCertificado;
        }
    }

    document.getElementById('certCodigo').textContent = cert.codigo;

    if (cert.qrUrl) {
        document.getElementById('certQr').src =
            'https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=' +
            encodeURIComponent(cert.qrUrl);
    }

    actualizarPreview();
    navigateTo('formulario');
    showToast(`Editando certificado ${cert.codigo}.`, 'info');
}

// ── Modal eliminación (Bootstrap 5) ───────────
function abrirModalEliminar(id) {
    eliminandoId = id;
    const modalEl = document.getElementById('deleteModal');
    deleteModalInstance = new bootstrap.Modal(modalEl);
    deleteModalInstance.show();
}

async function confirmarEliminar() {
    if (!eliminandoId) return;

    let eliminadoServer = false;

    try {
        const response = await fetch(`${API_URL}/certificados/${eliminandoId}`, {
            method: 'DELETE'
        });
        if (response.ok) eliminadoServer = true;
    } catch (e) {}

    // Eliminar definitivamente en LocalStorage también
    const locales = getLocalCertificados();
    const idx = locales.findIndex(c => c.id == eliminandoId);
    if (idx >= 0) {
        locales.splice(idx, 1);
        saveLocalCertificados(locales);
    }

    showToast('Certificado eliminado correctamente.');

    if (deleteModalInstance) deleteModalInstance.hide();
    eliminandoId = null;
    cargarHistorial();
}

// ── Inicialización ─────────────────────────────
document.addEventListener('DOMContentLoaded', () => {
    setFechaHoy();
    document.getElementById('observaciones').value = PARRAFO_CIERRE_DEFAULT;
    actualizarPreview();
});
