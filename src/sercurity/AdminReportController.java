package sercurity;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminReportController {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/revenue")
    public RevenueReport getRevenueReport() {
        return new RevenueReport("1000000 USD");
    }
}