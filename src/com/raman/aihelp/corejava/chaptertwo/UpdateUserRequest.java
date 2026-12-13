package com.raman.aihelp.corejava.chaptertwo;

class UpdateUserRequest {

    Integer age;
    Boolean active;
    Integer loginLimit;

    public UpdateUserRequest(
            Integer age,
            Boolean active,
            Integer loginLimit) {

        this.age = age;
        this.active = active;
        this.loginLimit = loginLimit;
    }
}
