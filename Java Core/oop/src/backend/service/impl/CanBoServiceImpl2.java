package backend.service.impl;

import backend.service.ICanBoService;
import entity.CanBo;

import java.util.List;

public class CanBoServiceImpl2 implements ICanBoService {
    @Override
    public List<CanBo> findAll() {
        return List.of();
    }

    @Override
    public List<CanBo> findByName(String ten) {
        return List.of();
    }

    @Override
    public boolean deleteByName(String ten) {
        return false;
    }

    @Override
    public boolean updateByName(String ten, String diaChi) {
        return false;
    }

    @Override
    public boolean save(CanBo canBo) {
        return false;
    }

    @Override
    public boolean existByName(String hoTen) {
        return false;
    }
}
