package modele.generationLabyrinthe.parcours;

import modele.generationLabyrinthe.LabyrintheRectangle;
import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.Case;
import modele.gestionPartie.LabyrintheGenerique;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class ParcoursProfondeur {
    /**
     * Permet de marquer les cases déjà dans la pile
     */
    private final boolean[][] markedMap;


    public ParcoursProfondeur(int width, int height){
        this.markedMap = new boolean[width][height];
    }
    public ParcoursProfondeur(LabyrintheGenerique labyrinthe) {this(labyrinthe.getWidth(),labyrinthe.getHeight());}
    /**
     * Marque la cellule pour la generation du labyrinthe
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     */
    public void markCell(int x, int y){
        this.markedMap[x][y]=true;
    }
    public void markCell(Case cell){
        this.markCell(cell.getX(),cell.getY());
    }

    /**
     * VÃ©rifie si la cellule est marquÃ©-+e
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     * @return True si marquee
     */
    public boolean isMarked(int x, int y){
        return this.markedMap[x][y];
    }
    public boolean isMarked(Case cell){
        return this.isMarked(cell.getX(),cell.getY());
    }

    /**
     *
     * @param targetCell Cible sous la forme d'une case
     * @param laby Labyrinthe dans lequel on cherche le voisin
     * @return Un voisin valide de la case, c'est-à-dire une case qui est dans le tableau, qui est non marquee. On ne vÃ©rifie pas que la case n'est pas un mur pour ne pas ralentir l'algorithme
     */
    public Case getCaseVoisine(Case targetCell, LabyrintheGenerique laby){
        int oldX=targetCell.getX();
        int oldY=targetCell.getY();

        int[][] coordVoisins={{oldX+1,oldY},{oldX-1,oldY},{oldX,oldY+1},{oldX,oldY-1}};
        List<Case> voisins=new ArrayList<>();

        for (int[] coord:
                coordVoisins) {
            if(laby.isWithinMaze(coord[0],coord[1])){
                voisins.add(new Case(coord));
            }
        }
        Case voisinValide;
        Collections.shuffle(voisins);
        while (!voisins.isEmpty()){
            voisinValide=voisins.remove(0);
            if(
                    !this.isMarked(voisinValide) //En enlevant cette condition, on peut réduire la taille des chemins, mais on perd la capacité de revenir en arrière.
                            &&
                    !laby.isWall(voisinValide.getX(),voisinValide.getY())
            ){
                return voisinValide;
            }
        }

        return null;
    }


    //Problème ? getCase voisine réutilise les voisins déjà vérifiés => Le chemin peut donc inclure des retours en arrière, mais peut être extrêment long
    public List<Case> getOnePath(LabyrintheGenerique laby){
        Stack<Case> path=new Stack<>();

        List<Case> finalPath=new ArrayList<>();

        Case entrance=new Case(laby.getEntrance().getX(),laby.getEntrance().getY());
        path.add(entrance);
        this.markCell(entrance);

        while(!path.isEmpty()){
            Case cell=path.peek();
            if(laby.isExit(cell.getX(),cell.getY())){
                finalPath.addAll(path);

                return finalPath;
            }else {
                Case voisin=this.getCaseVoisine(cell,laby);

                if(!(voisin==null)){
                    this.markCell(voisin);
                    path.add(voisin);
                }else {
                    path.pop();
                }
            }
        }
        return finalPath;
    }


}
