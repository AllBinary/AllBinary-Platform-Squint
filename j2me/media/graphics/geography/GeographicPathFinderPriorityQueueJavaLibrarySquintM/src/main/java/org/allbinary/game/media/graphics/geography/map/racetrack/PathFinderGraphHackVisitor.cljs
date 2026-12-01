;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.game.media.graphics.geography.map.racetrack

;;1.4.2
(ns PathFinderGraphHackVisitor (:require-macros [JR]))

(JR/register 'PathFinderGraphHackVisitor 'BasePathFinderGraphVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_4 [this p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_edgeMinimum (volatile! p_edgeMinimum) l_minPathWeight (volatile! p_minPathWeight) l_maxPathWeight (volatile! p_maxPathWeight)]
        (BasePathFinderGraphVisitor/jinit_4 this @l_geographicMapInterface @l_edgeMinimum @l_minPathWeight @l_maxPathWeight) (jinitfields this))
  this)

(defn jnew_4 [p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight ]
  (let [o (JR/alloc 'PathFinderGraphHackVisitor)] (jinit_4 o p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight) o))

    
(defn jm_visit_3 [this p_graph p_startPathFindingNodeList p_endPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList)]
        (JR/invoke this :jm_fixStart_2 @l_graph @l_startPathFindingNodeList)
        (JR/invoke this :jm_fixEnd_2 @l_graph @l_endPathFindingNodeList)
        (JR/invoke this :jm_fixOverPassEdges_1 @l_graph)))
(JR/signature 'PathFinderGraphHackVisitor :jm_visit_3 "Ljava/lang/Object;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_visit_3)

    
(defn jm_fixStart_2 [this p_graph p_startPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_startPathFindingNodeList (volatile! p_startPathFindingNodeList)]
        nil))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixStart_2 "Ljava/lang/Object;Lorg/allbinary/util/BasicArrayList;" 'jm_fixStart_2)

    
(defn jm_fixEnd_2 [this p_graph p_endPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList)]
        nil))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixEnd_2 "Ljava/lang/Object;Lorg/allbinary/util/BasicArrayList;" 'jm_fixEnd_2)

    
(defn jm_fixOverPassEdges_1 [this p_graph]
  (let [ l_graph (volatile! p_graph)]
        nil))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixOverPassEdges_1 "Ljava/lang/Object;" 'jm_fixOverPassEdges_1)

    
(defn jm_fixPath_3 [this p_startPathFindingNodeList p_endPathFindingNodeList p_pathList]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_pathList (volatile! p_pathList)]
        nil))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixPath_3 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_fixPath_3)

    
(defn jm_removeOverPassEdges_1 [this p_pathList]
  (let [ l_pathList (volatile! p_pathList)]
        nil))
(JR/signature 'PathFinderGraphHackVisitor :jm_removeOverPassEdges_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_removeOverPassEdges_1)

    
(defn jm_isValid_1 [this p_graphPath]
  (let [ l_graphPath (volatile! p_graphPath)]
        false))
(JR/signature 'PathFinderGraphHackVisitor :jm_isValid_1 "Ljava/lang/Object;" 'jm_isValid_1)



