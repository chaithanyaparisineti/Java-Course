<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Product Result</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f6f9; margin: 0; padding: 40px 16px; }
        .card { max-width: 460px; margin: auto; padding: 28px; background: white; border-radius: 10px; box-shadow: 0 4px 18px #00000012; }
        h2 { color: #187344; }
        p { padding: 10px 0; border-bottom: 1px solid #eee; }
        a { display: inline-block; margin-top: 16px; color: #1769aa; }
    </style>
</head>
<body>
<div class="card">
    <h2>Product Submitted Successfully!</h2>
    <h3>Product Details</h3>
    <p><strong>Name:</strong> ${product.name}</p>
    <p><strong>Price:</strong> ${product.price}</p>
    <p><strong>Category:</strong> ${product.category}</p>
    <a href="${pageContext.request.contextPath}/product">Add Another Product</a>
</div>
</body>
</html>
