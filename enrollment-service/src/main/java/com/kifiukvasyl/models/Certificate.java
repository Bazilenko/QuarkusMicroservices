package com.kifiukvasyl.models;

import java.util.Date;

public class Certificate {
    public Long id;
    public Long enrollmentId;
    public String certificateUrl;
    public Date issuedAt;

    public Certificate(Long id, Long enrollmentId, String certificateUrl, Date issuedAt) {
        this.id = id;
        this.enrollmentId = enrollmentId;
        this.certificateUrl = certificateUrl;
        this.issuedAt = issuedAt;
    }
}
