
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Registration</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">

                <div class="card shadow">
                    <div class="card-header bg-primary text-white text-center">
                        <h3>Student Registration</h3>
                    </div>

                    <div class="card-body">
                        <span class="text-success">${success }</span>

                        <form action="reg" method="post">

                            <!-- Student Name -->
                            <div class="mb-3">
                                <label class="form-label">Student Name</label>
                                <input type="text" class="form-control"
                                    placeholder="Enter student name" name="name" required>
                            </div>

                            <!-- Email -->
                            <div class="mb-3">
                                <label class="form-label">Email</label>
                                <input type="email" class="form-control"
                                    placeholder="Enter email" name="email" required>
                            </div>

                            <!-- Phone -->
                            <div class="mb-3">
                                <label class="form-label">Phone Number</label>
                                <input type="text" class="form-control"
                                    placeholder="Enter phone number" name="phone" required>
                            </div>

                            <!-- Course -->
                            <div class="mb-3">
                                <label class="form-label">Course</label>
                                <input type="text" class="form-control"
                                    placeholder="Enter course name" name="course" required>
                            </div>

                            <!-- Fees -->
                            <div class="mb-3">
                                <label class="form-label">Course Fees</label>
                                <input type="number" class="form-control"
                                    placeholder="Enter course fees"
                                    min="0" step="0.01" name="fees" required>
                            </div>

                            <!-- Buttons -->
                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-success">
                                    Register Student
                                </button>

                                <button type="reset" class="btn btn-secondary">
                                    Reset
                                </button>
                            </div>

                        </form>

                    </div>
                </div>

            </div>
        </div>
    </div>

</body>
</html>
