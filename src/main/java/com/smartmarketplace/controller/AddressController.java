package com.smartmarketplace.controller;

import com.smartmarketplace.model.Address;
import com.smartmarketplace.service.AddressService;
import com.smartmarketplace.support.SessionUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/alamat")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping
    public String daftar(HttpSession session, Model model) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        model.addAttribute("alamatList", addressService.daftarAlamat(SessionUtil.userId(session)));
        return "addresses";
    }

    @PostMapping
    public String tambah(@RequestParam String namaLabel, @RequestParam String jalan, @RequestParam String kota,
                        @RequestParam String provinsi, @RequestParam String kodePos, HttpSession session) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        addressService.tambah(SessionUtil.userId(session), new Address(namaLabel, jalan, kota, provinsi, kodePos));
        return "redirect:/alamat";
    }

    @PostMapping("/{id}/hapus")
    public String hapus(@PathVariable Long id, HttpSession session) {
        if (!SessionUtil.isBuyer(session)) {
            return "redirect:/login";
        }
        addressService.hapus(SessionUtil.userId(session), id);
        return "redirect:/alamat";
    }
}
