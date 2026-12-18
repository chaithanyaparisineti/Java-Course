<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Product Registration</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f6f9; margin: 0; padding: 40px 16px; }
        .card { max-width: 460px; margin: auto; padding: 28px; background: white; border-radius: 10px; box-shadow: 0 4px 18px #00000012; }
        h2 { margin-top: 0; color: #243247; }
        label { display: block; margin: 16px 0 7px; font-weight: 600; }
        input, select { box-sizing: border-box; width: 100%; padding: 11px; border: 1px solid #ccd3dd; border-radius: 5px; }
        button { margin-top: 22px; width: 100%; padding: 12px; border: 0; border-radius: 5px; background: #1769aa; color: white; font-size: 16px; cursor: pointer; }
    </style>
</head>
<body>
<div class="card">
    <h2>Product Registration Form</h2>
    <form action="${pageContext.request.contextPath}/submit" method="post">
        <label for="name">Product Name</label>
        <input id="name" type="text" name="name" maxlength="100" required>

        <label for="price">Product Price</label>
        <input id="price" type="number" name="price" min="0" step="0.01" required>

        <label for="category">Category</label>
        <select id="category" name="category" required>
            <option value="">Select a category</option>
            <option value="Electronics">Electronics</option>
            <option value="Clothing">Clothing</option>
            <option value="Food">Food</option>
        </select>
        <button type="submit">Submit Product</button>
    </form>
</div>
</body>
</html>
