/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Angazovanje;

/**
 *
 * @author Korisnik
 */
public class ModelTabeleAngazovanja extends AbstractTableModel{
    String[] kolone = {"naziv", "kod", "espb"};
    private List<Angazovanje> lista = new ArrayList<>();

    public List<Angazovanje> getLista() {
        return lista;
    }

    public void setLista(List<Angazovanje> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }
    
    

    public ModelTabeleAngazovanja(List<Angazovanje> angazovanjaProfesora) {
        this.lista = angazovanjaProfesora;
    }
    
    

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Angazovanje a = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return a.getPredmet().getNaziv();
            case 1:
                return a.getPredmet().getKod();
            case 2: 
                return a.getPredmet().getEspb();
            default:
                return " ";
        } 
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
}
