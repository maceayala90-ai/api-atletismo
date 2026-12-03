const API = '/api';
const state = { entity: 'sedes', editId: null, data: { sedes: [], pistas: [], disciplinas: [], entrenadores: [], atletas: [], torneos: [], inscripciones: [], reservas: [] } };

const TABS = [
    { id: 'sedes', label: 'Sedes', icon: 'bi-building' },
    { id: 'pistas', label: 'Pistas', icon: 'bi-geo-alt' },
    { id: 'disciplinas', label: 'Disciplinas', icon: 'bi-lightning-charge' },
    { id: 'entrenadores', label: 'Entrenadores', icon: 'bi-person-badge' },
    { id: 'atletas', label: 'Atletas', icon: 'bi-person-arms-up' },
    { id: 'torneos', label: 'Torneos', icon: 'bi-trophy' },
    { id: 'inscripciones', label: 'Inscripciones', icon: 'bi-card-checklist' },
    { id: 'reservas', label: 'Reservas Pista', icon: 'bi-clock-history' }
];

const CFG = {
    sedes: {
        title: 'Gestión de Sedes', sub: 'Complejos deportivos registrados', ep: '/sedes',
        cols: ['ID', 'Nombre', 'Dirección', 'Ciudad', 'Teléfono', 'Acciones'],
        row: x => [x.id, x.nombre, x.direccion, x.ciudad, x.telefono || '-'],
        fields: [
            { n: 'nombre', l: 'Nombre', t: 'text', r: true },
            { n: 'direccion', l: 'Dirección', t: 'text', r: true },
            { n: 'ciudad', l: 'Ciudad', t: 'text', r: true },
            { n: 'telefono', l: 'Teléfono', t: 'text' }
        ]
    },
    pistas: {
        title: 'Gestión de Pistas', sub: 'Pistas atléticas y su sede', ep: '/pistas',
        cols: ['ID', 'Nombre', 'Superficie', 'Longitud', 'Andariveles', 'Sede', 'Acciones'],
        row: x => [x.id, x.nombre, x.tipoSuperficie, x.longitudMetros + ' m', x.andariveles, x.sede?.nombre || '-'],
        fields: [
            { n: 'nombre', l: 'Nombre', t: 'text', r: true },
            { n: 'tipoSuperficie', l: 'Superficie', t: 'text', r: true },
            { n: 'longitudMetros', l: 'Longitud (m)', t: 'number', step: '0.1', r: true },
            { n: 'andariveles', l: 'Andariveles', t: 'number', r: true },
            { n: 'sedeId', l: 'Sede', t: 'select', src: 'sedes', lbl: s => s.nombre, r: true }
        ],
        payload: f => ({ nombre: f.nombre, tipoSuperficie: f.tipoSuperficie, longitudMetros: +f.longitudMetros, andariveles: +f.andariveles, sede: { id: +f.sedeId } }),
        map: x => ({ ...x, sedeId: x.sede?.id })
    },
    disciplinas: {
        title: 'Gestión de Disciplinas', sub: 'Pruebas oficiales', ep: '/disciplinas',
        cols: ['ID', 'Nombre', 'Categoría', 'Unidad', 'Descripción', 'Acciones'],
        row: x => [x.id, x.nombre, x.categoria, x.unidadMedida, x.descripcion || '-'],
        fields: [
            { n: 'nombre', l: 'Nombre', t: 'text', r: true },
            { n: 'categoria', l: 'Categoría', t: 'text', r: true },
            { n: 'unidadMedida', l: 'Unidad de Medida', t: 'text', r: true },
            { n: 'descripcion', l: 'Descripción', t: 'text' }
        ]
    },
    entrenadores: {
        title: 'Gestión de Entrenadores', sub: 'Cuerpo técnico', ep: '/entrenadores',
        cols: ['ID', 'Nombre', 'DNI', 'Email', 'Especialidad', 'Acciones'],
        row: x => [x.id, x.nombre + ' ' + x.apellido, x.dni, x.email || '-', x.especialidad || '-'],
        fields: [
            { n: 'nombre', l: 'Nombre', t: 'text', r: true },
            { n: 'apellido', l: 'Apellido', t: 'text', r: true },
            { n: 'dni', l: 'DNI', t: 'text', r: true },
            { n: 'email', l: 'Email', t: 'email' },
            { n: 'especialidad', l: 'Especialidad', t: 'text' }
        ]
    },
    atletas: {
        title: 'Gestión de Atletas', sub: 'Deportistas federados', ep: '/atletas',
        cols: ['ID', 'Atleta', 'DNI', 'Nacimiento', 'Género', 'Nacionalidad', 'Entrenador', 'Acciones'],
        row: x => [x.id, x.nombre + ' ' + x.apellido, x.dni, x.fechaNacimiento, x.genero, x.nacionalidad || '-', x.entrenador ? x.entrenador.nombre + ' ' + x.entrenador.apellido : '-'],
        fields: [
            { n: 'nombre', l: 'Nombre', t: 'text', r: true },
            { n: 'apellido', l: 'Apellido', t: 'text', r: true },
            { n: 'dni', l: 'DNI', t: 'text', r: true },
            { n: 'fechaNacimiento', l: 'Nacimiento', t: 'date', r: true },
            { n: 'genero', l: 'Género', t: 'select', opts: ['Femenino', 'Masculino', 'Otro'], r: true },
            { n: 'nacionalidad', l: 'Nacionalidad', t: 'text' },
            { n: 'entrenadorId', l: 'Entrenador', t: 'select', src: 'entrenadores', lbl: e => e.nombre + ' ' + e.apellido }
        ],
        payload: f => ({ nombre: f.nombre, apellido: f.apellido, dni: f.dni, fechaNacimiento: f.fechaNacimiento, genero: f.genero, nacionalidad: f.nacionalidad, entrenador: f.entrenadorId ? { id: +f.entrenadorId } : null }),
        map: x => ({ ...x, entrenadorId: x.entrenador?.id || '' })
    },
    torneos: {
        title: 'Gestión de Torneos', sub: 'Competencias oficiales', ep: '/torneos',
        cols: ['ID', 'Nombre', 'Inicio', 'Fin', 'Estado', 'Sede', 'Acciones'],
        row: x => [x.id, x.nombre, x.fechaInicio, x.fechaFin, x.estado, x.sede?.nombre || '-'],
        fields: [
            { n: 'nombre', l: 'Nombre', t: 'text', r: true },
            { n: 'fechaInicio', l: 'Inicio', t: 'date', r: true },
            { n: 'fechaFin', l: 'Fin', t: 'date', r: true },
            { n: 'estado', l: 'Estado', t: 'select', opts: ['PROGRAMADO', 'EN_CURSO', 'FINALIZADO', 'CANCELADO'], r: true },
            { n: 'sedeId', l: 'Sede', t: 'select', src: 'sedes', lbl: s => s.nombre, r: true }
        ],
        payload: f => ({ nombre: f.nombre, fechaInicio: f.fechaInicio, fechaFin: f.fechaFin, estado: f.estado, sede: { id: +f.sedeId } }),
        map: x => ({ ...x, sedeId: x.sede?.id })
    },
    inscripciones: {
        title: 'Gestión de Inscripciones', sub: 'Inscripciones y resultados', ep: '/inscripciones',
        cols: ['ID', 'Torneo', 'Atleta', 'Disciplina', 'Dorsal', 'Marca', 'Pos.', 'Acciones'],
        row: x => [x.id, x.torneo?.nombre || '-', x.atleta ? x.atleta.nombre + ' ' + x.atleta.apellido : '-', x.disciplina?.nombre || '-', x.dorsal || '-', x.marcaRegistrada || '-', x.posicion || '-'],
        fields: [
            { n: 'torneoId', l: 'Torneo', t: 'select', src: 'torneos', lbl: t => t.nombre, r: true },
            { n: 'atletaId', l: 'Atleta', t: 'select', src: 'atletas', lbl: a => a.nombre + ' ' + a.apellido, r: true },
            { n: 'disciplinaId', l: 'Disciplina', t: 'select', src: 'disciplinas', lbl: d => d.nombre, r: true },
            { n: 'fechaInscripcion', l: 'Fecha', t: 'date', r: true },
            { n: 'dorsal', l: 'Dorsal', t: 'number' },
            { n: 'marcaRegistrada', l: 'Marca', t: 'text' },
            { n: 'posicion', l: 'Posición', t: 'number' }
        ],
        payload: f => ({ fechaInscripcion: f.fechaInscripcion, dorsal: f.dorsal ? +f.dorsal : null, marcaRegistrada: f.marcaRegistrada || null, posicion: f.posicion ? +f.posicion : null, torneo: { id: +f.torneoId }, atleta: { id: +f.atletaId }, disciplina: { id: +f.disciplinaId } }),
        map: x => ({ ...x, torneoId: x.torneo?.id, atletaId: x.atleta?.id, disciplinaId: x.disciplina?.id })
    },
    reservas: {
        title: 'Reservas de Pista', sub: 'Turnos de entrenamiento', ep: '/reservas',
        cols: ['ID', 'Pista', 'Fecha', 'Horario', 'Atleta', 'Motivo', 'Estado', 'Acciones'],
        row: x => [x.id, x.pista?.nombre || '-', x.fecha, (x.horaInicio || '').slice(0,5) + ' - ' + (x.horaFin || '').slice(0,5), x.atleta ? x.atleta.nombre + ' ' + x.atleta.apellido : '-', x.motivo || '-', x.estado],
        fields: [
            { n: 'pistaId', l: 'Pista', t: 'select', src: 'pistas', lbl: p => p.nombre, r: true },
            { n: 'fecha', l: 'Fecha', t: 'date', r: true },
            { n: 'horaInicio', l: 'Hora Inicio', t: 'time', r: true },
            { n: 'horaFin', l: 'Hora Fin', t: 'time', r: true },
            { n: 'atletaId', l: 'Atleta', t: 'select', src: 'atletas', lbl: a => a.nombre + ' ' + a.apellido },
            { n: 'entrenadorId', l: 'Entrenador', t: 'select', src: 'entrenadores', lbl: e => e.nombre + ' ' + e.apellido },
            { n: 'motivo', l: 'Motivo', t: 'text' },
            { n: 'estado', l: 'Estado', t: 'select', opts: ['CONFIRMADA', 'PENDIENTE', 'CANCELADA'], r: true }
        ],
        payload: f => ({ fecha: f.fecha, horaInicio: f.horaInicio.length === 5 ? f.horaInicio + ':00' : f.horaInicio, horaFin: f.horaFin.length === 5 ? f.horaFin + ':00' : f.horaFin, motivo: f.motivo, estado: f.estado, pista: { id: +f.pistaId }, atleta: f.atletaId ? { id: +f.atletaId } : null, entrenador: f.entrenadorId ? { id: +f.entrenadorId } : null }),
        map: x => ({ ...x, pistaId: x.pista?.id, atletaId: x.atleta?.id || '', entrenadorId: x.entrenador?.id || '', horaInicio: (x.horaInicio || '').slice(0,5), horaFin: (x.horaFin || '').slice(0,5) })
    }
};

function el(tag, cls, parent) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (parent) parent.appendChild(e);
    return e;
}

const modalBox = el('div', 'modal fade', document.body);
modalBox.tabIndex = -1;
const dlg = el('div', 'modal-dialog modal-dialog-centered', modalBox);
const cnt = el('div', 'modal-content border-0 shadow', dlg);
const hdr = el('div', 'modal-header bg-dark text-white', cnt);
const modalTitle = el('h5', 'modal-title', hdr);
const btnCloseX = el('button', 'btn-close btn-close-white', hdr);
btnCloseX.type = 'button';
btnCloseX.setAttribute('data-bs-dismiss', 'modal');

const formEl = el('form', '', cnt);
const modalFields = el('div', 'modal-body', formEl);
const ftr = el('div', 'modal-footer bg-light', formEl);
const btnCancel = el('button', 'btn btn-secondary', ftr);
btnCancel.type = 'button';
btnCancel.textContent = 'Cancelar';
btnCancel.setAttribute('data-bs-dismiss', 'modal');
const btnSave = el('button', 'btn btn-primary fw-semibold', ftr);
btnSave.type = 'submit';
btnSave.textContent = 'Guardar';

const bsModal = new bootstrap.Modal(modalBox);

function showMsg(txt, type = 'success') {const box = document.getElementById('alertContainer');
box.innerHTML = '';
const d = el('div', 'alert alert-' + type + ' alert-dismissible fade show', box);
d.textContent = txt;
const b = el('button', 'btn-close', d);
b.type = 'button';
b.setAttribute('data-bs-dismiss', 'alert');
}
function buildForm(vals = {}) {
modalFields.innerHTML = '';
CFG[state.entity].fields.forEach(f => {
const grp = el('div', 'mb-3', modalFields);
const lbl = el('label', 'form-label fw-semibold', grp);
lbl.textContent = f.l;
const val = vals[f.n] ?? '';
if (f.t === 'select') {
const sel = el('select', 'form-select', grp);
sel.name = f.n;
if (f.r) sel.required = true;
const o0 = el('option', '', sel);
o0.value = '';
o0.textContent = '-- Seleccionar --';
if (f.opts) {
f.opts.forEach(o => {
const op = el('option', '', sel);
op.value = o;
op.textContent = o;
if (val === o) op.selected = true;
});
} else if (f.src) {
state.data[f.src].forEach(item => {
const op = el('option', '', sel);
op.value = item.id;
op.textContent = f.lbl(item);
if (+val === item.id) op.selected = true;
});
}
} else {
const inp = el('input', 'form-control', grp);
inp.type = f.t;
inp.name = f.n;
inp.value = val;
if (f.step) inp.step = f.step;
if (f.r) inp.required = true;
}
});
}
function renderTabs() {
let nav = document.getElementById('tabsBar');
if (!nav) {
const panel = document.querySelector('.main-panel');
nav = el('div', 'nav nav-pills mb-3');
nav.id = 'tabsBar';
panel.parentNode.insertBefore(nav, panel);
}
nav.innerHTML = '';
TABS.forEach(t => {
const b = el('button', 'nav-link' + (state.entity === t.id ? ' active' : ''), nav);
b.type = 'button';
b.textContent = t.label;
b.onclick = () => { state.entity = t.id; renderTabs(); renderTable(); };
});
}
function renderTable() {
const c = CFG[state.entity];
document.getElementById('panelTitle').textContent = c.title;
document.getElementById('panelSubtitle').textContent = c.sub;
const panel = document.querySelector('.main-panel');
let wrap = panel.querySelector('.table-responsive');
if (!wrap) wrap = el('div', 'table-responsive', panel);
wrap.innerHTML = '';
const tbl = el('table', 'table table-hover align-middle mb-0', wrap);
const thead = el('thead', '', tbl);
const trH = el('tr', '', thead);
c.cols.forEach(col => { const th = el('th', '', trH); th.textContent = col; });
const tbody = el('tbody', '', tbl);
const rows = state.data[state.entity];
if (!rows.length) {
const tr = el('tr', '', tbody);
const td = el('td', 'text-center text-muted py-4', tr);
td.colSpan = c.cols.length;
td.textContent = 'No hay registros cargados aún.';
return;
}
rows.forEach(item => {
const tr = el('tr', '', tbody);
c.row(item).forEach(val => { const td = el('td', '', tr); td.textContent = val; });
const tdAct = el('td', '', tr);
const bEdit = el('button', 'btn btn-sm btn-outline-primary me-1', tdAct);
bEdit.type = 'button';
bEdit.textContent = 'Editar';
bEdit.onclick = () => {
state.editId = item.id;
modalTitle.textContent = 'Editar Registro #' + item.id;
buildForm(c.map ? c.map(item) : item);
bsModal.show();
};
const bDel = el('button', 'btn btn-sm btn-outline-danger', tdAct);
bDel.type = 'button';
bDel.textContent = 'Eliminar';
bDel.onclick = async () => {
if (!confirm('¿Eliminar registro #' + item.id + '?')) return;
const res = await fetch(API + c.ep + '/' + item.id, { method: 'DELETE' });
if (res.ok) { showMsg('Registro eliminado.'); loadAll(); }
else showMsg('No se puede eliminar porque tiene datos asociados.', 'danger');
};
});
}
async function loadAll() {
await Promise.all(Object.keys(CFG).map(async k => {
const r = await fetch(API + CFG[k].ep);
if (r.ok) state.data[k] = await r.json();
}));
document.getElementById('kpiSedes').textContent = state.data.sedes.length;
document.getElementById('kpiPistas').textContent = state.data.pistas.length;
document.getElementById('kpiAtletas').textContent = state.data.atletas.length;
document.getElementById('kpiEntrenadores').textContent = state.data.entrenadores.length;
document.getElementById('kpiTorneos').textContent = state.data.torneos.length;
document.getElementById('kpiDisciplinas').textContent = state.data.disciplinas.length;
document.getElementById('kpiInscripciones').textContent = state.data.inscripciones.length;
document.getElementById('kpiReservas').textContent = state.data.reservas.length;
renderTable();
}
document.getElementById('btnNuevo').onclick = () => {
state.editId = null;
modalTitle.textContent = 'Nuevo Registro';
buildForm();
bsModal.show();
};
formEl.onsubmit = async (e) => {
e.preventDefault();
const c = CFG[state.entity];
const raw = Object.fromEntries(new FormData(formEl).entries());
const body = c.payload ? c.payload(raw) : raw;
const url = state.editId ? API + c.ep + '/' + state.editId : API + c.ep;
const res = await fetch(url, {
method: state.editId ? 'PUT' : 'POST',
headers: { 'Content-Type': 'application/json' },
body: JSON.stringify(body)
});
if (res.ok) {
bsModal.hide();
showMsg(state.editId ? 'Registro actualizado.' : 'Registro creado.');
loadAll();
} else {
const err = await res.json();
showMsg(err.mensaje || 'Error al guardar.', 'danger');
}
};
renderTabs();
loadAll();