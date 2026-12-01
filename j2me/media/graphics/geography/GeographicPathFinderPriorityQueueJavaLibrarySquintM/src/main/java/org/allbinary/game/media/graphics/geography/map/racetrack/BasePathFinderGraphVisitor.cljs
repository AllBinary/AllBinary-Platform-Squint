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
(ns BasePathFinderGraphVisitor (:require-macros [JR]))

(JR/register 'BasePathFinderGraphVisitor 'PathFinderGraphVisitorBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :geographicMapInterface nil)
  (JR/fdefault this :edgeMinimum 0)
  (JR/fdefault this :minPathWeight 0)
  (JR/fdefault this :maxPathWeight 0)
  this)

    
(defn jinit_4 [this p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_edgeMinimum (volatile! p_edgeMinimum) l_minPathWeight (volatile! p_minPathWeight) l_maxPathWeight (volatile! p_maxPathWeight)]
    (PathFinderGraphVisitorBase/jinit_0 this) (jinitfields this)
        (JR/fset this :geographicMapInterface @l_geographicMapInterface)
        (JR/fset this :edgeMinimum @l_edgeMinimum)
        (JR/fset this :minPathWeight @l_minPathWeight)
        (JR/fset this :maxPathWeight @l_maxPathWeight))
  this)

(defn jnew_4 [p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight ]
  (let [o (JR/alloc 'BasePathFinderGraphVisitor)] (jinit_4 o p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight) o))

    
(defn jm_visit_3 [this p_graph p_startPathFindingNodeList p_endPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList)]
        nil))
(JR/signature 'BasePathFinderGraphVisitor :jm_visit_3 "Ljava/lang/Object;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_visit_3)

    
(defn jm_fixPath_3 [this p_startPathFindingNodeList p_endPathFindingNodeList p_pathList]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_pathList (volatile! p_pathList) l_startPathFindingNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_startPathFindingNode nil)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_startPathFindingNodeList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_startPathFindingNode (JR/invoke @l_startPathFindingNodeList :jm_get_1 @l_index))
            (JR/invoke @l_pathList :jm_remove_1 (JR/fget @l_startPathFindingNode :geographicMapCellPosition))
            (JR/invoke @l_pathList :jm_addAt_2 0 (JR/fget @l_startPathFindingNode :geographicMapCellPosition))))))
(JR/signature 'BasePathFinderGraphVisitor :jm_fixPath_3 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_fixPath_3)

    
(defn jm_isValid_1 [this p_graphPath]
  (let [ l_graphPath (volatile! p_graphPath)]
        false))
(JR/signature 'BasePathFinderGraphVisitor :jm_isValid_1 "Ljava/lang/Object;" 'jm_isValid_1)

    
(defn jm_getInvalidReason_1 [this p_graphPath]
  (let [ l_graphPath (volatile! p_graphPath)]
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
(JR/signature 'BasePathFinderGraphVisitor :jm_getInvalidReason_1 "Ljava/lang/Object;" 'jm_getInvalidReason_1)



