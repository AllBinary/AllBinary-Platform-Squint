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
;; package org.allbinary.media.graphics.geography.pathfinding

;;1.4.2
(ns PathFinderGraphVisitorBase (:require-macros [JR]))

(JR/register 'PathFinderGraphVisitorBase nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PathFinderGraphVisitorBase)] (jinit_0 o) o))

    
(defn jm_visit_3 [this p_graph p_startPathFindingNodeList p_endPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathFinderGraphVisitorBase :jm_visit_3 "Ljava/lang/Object;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_visit_3)

    
(defn jm_fixPath_3 [this p_startPathFindingNodeList p_endPathFindingNodeList p_pathList]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_pathList (volatile! p_pathList)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathFinderGraphVisitorBase :jm_fixPath_3 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_fixPath_3)

    
(defn jm_isValid_1 [this p_graphPath]
  (let [ l_graphPath (volatile! p_graphPath)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathFinderGraphVisitorBase :jm_isValid_1 "Ljava/lang/Object;" 'jm_isValid_1)

    
(defn jm_getInvalidReason_1 [this p_graphPath]
  (let [ l_graphPath (volatile! p_graphPath)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathFinderGraphVisitorBase :jm_getInvalidReason_1 "Ljava/lang/Object;" 'jm_getInvalidReason_1)



