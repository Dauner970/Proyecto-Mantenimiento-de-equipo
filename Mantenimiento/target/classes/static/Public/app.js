// ◆ Listar equipos
data.forEach(e => {
    tbody.innerHTML += `
      <tr>
        <td>${e.id ?? ''}</td>
        <td>${e.nombre ?? 'Sin nombre'}</td>
        <td>${e.marca ?? 'Sin marca'}</td>
        <td>${e.estado ?? 'Sin estado'}</td>
        <td>
          <button class="btn btn-danger btn-sm" onclick="eliminarEquipo(${e.id})">Eliminar</button>
        </td>
      </tr>
    `;
});



// ◆ Crear nuevo equipo
document.getElementById('formEquipo').addEventListener('submit', function(e) {
    e.preventDefault();
    const equipo = {
        nombre: document.getElementById('nombre').value,
        marca: document.getElementById('marca').value,
        estado: document.getElementById('estado').value
    };
    fetch('/api/equipos', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(equipo)
    })
        .then(res => {
            if (res.ok) {
                alert('Equipo guardado');
                cargarEquipos();
                this.reset();
            } else {
                alert('Error al guardar');
            }
        });
});

function cargarTecnicos() {
    fetch('/api/tecnicos')
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById('tecnico');
            select.innerHTML = '<option value="">Seleccione un técnico</option>';
            data.forEach(t => {
                select.innerHTML += `<option value="${t.id}">${t.nombre}</option>`;
            });
        });
}


// ◆ Inicializar
cargarEquipos();

function eliminarEquipo(id) {
    if (confirm('¿Estás seguro de que deseas eliminar este equipo?')) {
        fetch(`/api/equipos/${id}`, {
            method: 'DELETE'
        })
            .then(res => {
                if (res.ok) {
                    alert('Equipo eliminado');
                    cargarEquipos(); // Recarga la tabla
                } else {
                    alert('Error al eliminar');
                }
            });
    }
}
