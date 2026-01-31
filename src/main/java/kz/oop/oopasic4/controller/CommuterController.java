package kz.oop.oopasic4.controller;

import kz.oop.oopasic4.dao.DBConnection;
import kz.oop.oopasic4.dao.PTMS2DAO;
import kz.oop.oopasic4.model.Commuter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.util.List;

@RestController
public class CommuterController {

    @GetMapping("/commuters")
    public List<Commuter> getCommuters() throws Exception {
        try (Connection conn = DBConnection.getConnection()) {
            PTMS2DAO dao = new PTMS2DAO(conn);
            return dao.getAllCommuters();
        }
    }
}
