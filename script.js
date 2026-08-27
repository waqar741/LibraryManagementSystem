async function loginUser(event) {
    event.preventDefault();

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();

    if (!username || !password) {
        alert("Please enter username and password.");
        return;
    }

    const response = await fetch("login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ username, password })
    });

    const result = await response.json();

    if (result.success) {
        window.location.href = "home.html";
    } else {
        alert(result.message);
    }
}

async function registerUser(event) {
    event.preventDefault();

    const username = document.getElementById("newUser").value.trim();
    const password = document.getElementById("newPassword").value.trim();
    const email = document.getElementById("newEmail").value.trim();
    const name = document.getElementById("newName").value.trim();

    if (!username || !password || !email || !name) {
        alert("Please fill in all fields.");
        return;
    }

    const response = await fetch("register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            username,
            password,
            email,
            name
        })
    });

    const result = await response.json();

    if (result.success) {
        alert("Registration successful.");
        window.location.href = "Login.html";
    } else {
        alert(result.message);
    }
}

async function addBook(event) {
    event.preventDefault();

    const title = document.getElementById("title").value.trim();
    const author = document.getElementById("author").value.trim();
    const isbn = document.getElementById("isbn").value.trim();

    if (!title || !author || !isbn) {
        alert("Please fill in all book fields.");
        return;
    }

    const response = await fetch("addBook", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            title,
            author,
            isbn
        })
    });

    const result = await response.json();

    if (result.success) {
        alert("Book added successfully.");
        window.location.href = "viewBook.html";
    } else {
        alert(result.message);
    }
}

async function updateBook(event) {
    event.preventDefault();

    const bookId = document.getElementById("bookId").value.trim();
    const title = document.getElementById("title").value.trim();
    const author = document.getElementById("author").value.trim();
    const isbn = document.getElementById("isbn").value.trim();

    if (!bookId || !title || !author || !isbn) {
        alert("Please fill in all book fields.");
        return;
    }

    const response = await fetch("updateBook", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            bookId,
            title,
            author,
            isbn
        })
    });

    const result = await response.json();

    if (result.success) {
        alert("Book updated successfully.");
        window.location.href = "viewBook.html";
    } else {
        alert(result.message);
    }
}

async function loadBooks() {
    const response = await fetch("books");
    const books = await response.json();

    const bookList = document.getElementById("book-list");
    bookList.innerHTML = "";

    books.forEach(book => {
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${book.title}</td>
            <td>${book.author}</td>
            <td>${book.isbn}</td>
        `;

        bookList.appendChild(row);
    });
}