package com.raman.aihelp.corejava.chaptertwo;

class User {

    private int age;

    private boolean active;

    private int loginLimit;

    User(int age, boolean active, int loginLimit) {

        // TODO 1:
        // Validate and initialize the domain state.
        validate(age, loginLimit);
        this.age = age;
        this.active = active;
        this.loginLimit = loginLimit;
    }

    public void update(UpdateUserRequest request) {

        // TODO 2:
        // Determine candidate values without
        // unboxing null references.
        if (request == null) {
            throw new IllegalArgumentException(
                    "Update request cannot be null");
        }
        int candidateAge = (request.age != null) ? request.age : this.age;
        boolean candidateActive = (request.active != null) ? request.active : this.active;
        int candidateLoginLimit = (request.loginLimit != null) ? request.loginLimit : this.loginLimit;

        // TODO 3:
        // Validate all candidate values before
        // modifying any existing state.
        validate(candidateAge, candidateLoginLimit);

        // TODO 4:
        // Apply the validated update.
        this.age = candidateAge;
        this.active = candidateActive;
        this.loginLimit = candidateLoginLimit;
    }

    private static void validate(int age, int loginLimit) {
        if (age < 18 || age > 120) {
            throw new IllegalArgumentException("age must be between 18 and 120");
        }
        if (loginLimit < 0) {
            throw new IllegalArgumentException("loginLimit must be non-negative");
        }
    }
}