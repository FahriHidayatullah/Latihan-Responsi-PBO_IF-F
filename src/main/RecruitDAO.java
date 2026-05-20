/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package main;

import java.util.List;

public interface RecruitDAO {
    void add(Kandidat k);
    List<Kandidat> getAll();
    void update(Kandidat k);
    void delete(int id);
}