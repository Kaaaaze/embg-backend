package com.embg.backend.sekolah;

import org.springframework.stereotype.Service;

@Service
class SekolahServiceImpl implements SekolahService {
    private final SekolahRepository repository;

    SekolahServiceImpl(SekolahRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean sekolahAda(int sekolahId) {
        return repository.adaSekolah(sekolahId);
    }
}