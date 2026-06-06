const API = "http://localhost:8080/productos";

const formulario = document.getElementById("productoForm");

const tabla = document.getElementById("tablaProductos");

const codigoInput = document.getElementById("codigo");

const errorCodigo = document.getElementById("errorCodigo");

window.onload = listarProductos();

// ======================================
// LISTAR PRODUCTOS
// ======================================
async function listarProductos() {

    const respuesta = await fetch(API);

    const productos = await respuesta.json();

    tabla.innerHTML = "";

    productos.forEach(producto => {

        tabla.innerHTML += `

            <tr>

                <td>${producto.id}</td>

                <td>${producto.codigo}</td>

                <td>${producto.nombre}</td>

                <td>${producto.precio}</td>

                <td>${producto.cantidad}</td>

                <td>${producto.estado}</td>

                <td>

                    <button class="btn-editar"
                            onclick="editarProducto(${producto.id})">

                        Editar

                    </button>

                    <button class="btn-eliminar"
                            onclick="eliminarProducto(${producto.id})">

                        Eliminar

                    </button>

                </td>

            </tr>
        `;
    });
}

// ======================================
// LIMPIAR ERROR
// ======================================
function limpiarErrorCodigo() {

    codigoInput.classList.remove("input-error");

    errorCodigo.textContent = "";
}

// ======================================
// LIMPIAR FORMULARIO
// ======================================
function limpiarFormulario() {

    document.getElementById("id").value = "";

    document.getElementById("nombre").value = "";

    document.getElementById("descripcion").value = "";

    document.getElementById("precio").value = "";

    document.getElementById("cantidad").value = "";

    document.getElementById("estado").value = "Activo";
}

// ======================================
// CAMBIO EN CÓDIGO
// ======================================
codigoInput.addEventListener("input", () => {

    limpiarErrorCodigo();

    limpiarFormulario();
});

// ======================================
// BUSCAR PRODUCTO POR CÓDIGO
// ======================================
codigoInput.addEventListener("blur", async () => {

    const codigo = codigoInput.value.trim();

    if (codigo === "") return;

    const respuesta = await fetch(API);

    const productos = await respuesta.json();

    const productoEncontrado =
        productos.find(p => p.codigo === codigo);

    if (productoEncontrado) {

        document.getElementById("id").value =
            productoEncontrado.id;

        document.getElementById("nombre").value =
            productoEncontrado.nombre;

        document.getElementById("descripcion").value =
            productoEncontrado.descripcion;

        document.getElementById("precio").value =
            productoEncontrado.precio;

        document.getElementById("cantidad").value =
            productoEncontrado.cantidad;

        document.getElementById("estado").value =
            productoEncontrado.estado;

        codigoInput.classList.add("input-error");

        errorCodigo.textContent =
            "Código existente. Producto cargado para editar.";
    }
});

// ======================================
// GUARDAR Y ACTUALIZAR
// ======================================
formulario.addEventListener("submit", async (e) => {

    e.preventDefault();

    const id = document.getElementById("id").value;

    const producto = {

        codigo: document.getElementById("codigo").value,

        nombre: document.getElementById("nombre").value,

        descripcion: document.getElementById("descripcion").value,

        precio: parseFloat(document.getElementById("precio").value),

        cantidad: parseInt(document.getElementById("cantidad").value),

        estado: document.getElementById("estado").value
    };

    // ======================================
    // VALIDACIONES
    // ======================================

    if (producto.nombre.trim() === "") {

        return;
    }

    if (producto.precio < 0) {

        return;
    }

    if (producto.cantidad < 0) {

        return;
    }

    try {

        // ======================================
        // ACTUALIZAR
        // ======================================
        if (id) {

            await fetch(`${API}/${id}`, {

                method: "PUT",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(producto)
            });

        } else {

            // ======================================
            // GUARDAR
            // ======================================
            const respuesta = await fetch(API, {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(producto)
            });

            if (!respuesta.ok) {

                codigoInput.classList.add("input-error");

                errorCodigo.textContent =
                    "El código ya existe";

                return;
            }
        }

        formulario.reset();

        limpiarErrorCodigo();

        document.getElementById("id").value = "";

        listarProductos();

    } catch (error) {

        console.error(error);
    }
});

// ======================================
// EDITAR PRODUCTO
// ======================================
async function editarProducto(id) {

    limpiarErrorCodigo();

    const respuesta = await fetch(`${API}/${id}`);

    const producto = await respuesta.json();

    document.getElementById("id").value =
        producto.id;

    document.getElementById("codigo").value =
        producto.codigo;

    document.getElementById("nombre").value =
        producto.nombre;

    document.getElementById("descripcion").value =
        producto.descripcion;

    document.getElementById("precio").value =
        producto.precio;

    document.getElementById("cantidad").value =
        producto.cantidad;

    document.getElementById("estado").value =
        producto.estado;
}

// ======================================
// ELIMINAR PRODUCTO
// ======================================
async function eliminarProducto(id) {

    const confirmar =
        confirm("¿Desea eliminar este producto?");

    if (confirmar) {

        await fetch(`${API}/${id}`, {

            method: "DELETE"
        });

        listarProductos();
    }
}