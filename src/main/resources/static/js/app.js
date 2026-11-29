const API_BASE = '/api';

const state = {
    activeEntity: 'sedes',
    editingId: null,
    data: {
        sedes: [],
        pistas: [],
        disciplinas: [],
        entrenadores: [],
        atletas: [],
        torneos: [],
        inscripciones: [],
        reservas: []
    }
};

const ENTITIES = {
    sedes: {
        title: 'Gestión de Sedes',
        subtitle: 'Administra los complejos deportivos registrados en el sistema',
        endpoint: '/sedes',
        columns: ['ID', 'Nombre', 'Dirección', 'Ciudad', 'Teléfono', 'Acciones'],
        renderRow: (item) => `
            <td><span class="badge bg-secondary">#${item.id}</span></td>
            <td class="fw-semibold">${item.nombre}</td>
            <td>${item.direccion}</td>
            <td>${item.ciudad}</td>
            <td>${item.telefono || '-'}</td>
            <td>${actionButtons(item.id)}</td>
        `,
        fields: [
            { name: 'nombre', label: 'Nombre de la Sede', type: 'text', required: true },
            { name: 'direccion', label: 'Dirección', type: 'text', required: true },
            { name: 'ciudad', label: 'Ciudad', type: 'text', required: true },
            { name: 'telefono', label: 'Teléfono', type: 'text', required: false }
        ]
    },
    pistas: {
        title: 'Gestión de Pistas',
        subtitle: 'Administra las pistas atléticas y su sede correspondiente',
        endpoint: '/pistas',
        columns: ['ID', 'Nombre', 'Superficie', 'Longitud (m)', 'Andariveles', 'Sede', 'Acciones'],
        renderRow: (item) => `
            <td><span class="badge bg-secondary">#${item.id}</span></td>
            <td class="fw-semibold">${item.nombre}</td>
            <td>${item.tipoSuperficie}</td>
            <td>${item.longitudMetros} m</td>
            <td>${item.andariveles}</td>
            <td><span class="badge bg-primary-subtle text-primary">${item.sede ? item.sede.nombre : '-'}</span></td>
            <td>${actionButtons(item.id)}</td>
        `,
        fields: [
            { name: 'nombre', label: 'Nombre de la Pista', type: 'text', required: true },
            { name: 'tipoSuperficie', label: 'Tipo de Superficie', type: 'text', required: true, placeholder: 'Ej: Sintética Tartán, Mondo' },
            { name: 'longitudMetros', label: 'Longitud (metros)', type: 'number', step: '0.1', required: true },
            { name: 'andariveles', label: 'Cantidad de Andariveles', type: 'number', required: true },
            { name: 'sedeId', label: 'Sede', type: 'select', source: 'sedes', optionLabel: (s) => s.nombre, required: true }
        ],
        buildPayload: (fd) => ({
            nombre: fd.get('nombre'),
            tipoSuperficie: fd.get('tipoSuperficie'),
            longitudMetros: parseFloat(fd.get('longitudMetros')),
            andariveles: parseInt(fd.get('andariveles')),
            sede: { id: parseInt(fd.get('sedeId')) }
        }),
        mapToForm: (item) => ({ ...item, sedeId: item.sede?.id })
    },
    disciplinas: {
        title: 'Gestión de Disciplinas',
        subtitle: 'Catálogo de pruebas de pista, campo y combinadas',
        endpoint: '/disciplinas',
        columns: ['ID', 'Nombre', 'Categoría', 'Unidad Medida', 'Descripción', 'Acciones'],
        renderRow: (item) => `
            <td><span class="badge bg-secondary">#${item.id}</span></td>
            <td class="fw-semibold">${item.nombre}</td>
            <td><span class="badge bg-info-subtle text-info">${item.categoria}</span></td>
            <td>${item.unidadMedida}</td>
            <td>${item.descripcion || '-'}</td>
            <td>${actionButtons(item.id)}</td>
        `,
        fields: [
            { name: 'nombre', label: 'Nombre de la Disciplina', type: 'text', required: true },
            { name: 'categoria', label: 'Categoría', type: 'text', required: true, placeholder: 'Ej: Velocidad, Fondo, Saltos, Lanzamientos' },
            { name: 'unidadMedida', label: 'Unidad de Medida', type: 'text', required: true, placeholder: 'Ej: Segundos, Metros, Puntos' },
            { name: 'descripcion', label: 'Descripción', type: 'text', required: false }
        ]
    },
    entrenadores: {
        title: 'Gestión de Entrenadores',
        subtitle: 'Cuerpo técnico y especialistas registrados',
        endpoint: '/entrenadores',
        columns: ['ID', 'Nombre Completo', 'DNI', 'Email', 'Especialidad', 'Acciones'],
        renderRow: (item) => `
            <td><span class="badge bg-secondary">#${item.id}</span></td>
            <td class="fw-semibold">${item.nombre} ${item.apellido}</td>
            <td>${item.dni}</td>
            <td>${item.email || '-'}</td>
            <td>${item.especialidad || '-'}</td>
            <td>${actionButtons(item.id)}</td>
        `,
        fields: [
            { name: 'nombre', label: 'Nombre', type: 'text', required: true },
            { name: 'apellido', label: 'Apellido', type: 'text', required: true },
            { name: 'dni', label: 'DNI', type: 'text', required: true },
            { name: 'email', label: 'Correo Electrónico', type: 'email', required: false },
            { name: 'especialidad', label: 'Especialidad', type: 'text', required: false }
        ]
    },