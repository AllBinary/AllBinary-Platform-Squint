;;
;; AllBinary Open License Version 1
;; Copyright (c) 2006 AllBinary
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

(ns PathFindingNodeCostInfo (:require-macros [JR]))

(JR/register 'PathFindingNodeCostInfo nil '[java.lang.Comparable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :pathFindingNodeCostInfoData nil)
  (JR/fdefault this :costFromStartP 0)
  (JR/fdefault this :costToEndP 0)
  (JR/fdefault this :totalCostP 0)
    (JR/fset this :pathFindingNodeCostInfoData (JR/scall 'PathFindingNodeCostInfoData :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_costFromStart p_costToGoal]
  (let [ l_costFromStart (volatile! p_costFromStart) l_costToGoal (volatile! p_costToGoal)]
    nil (jinitfields this)
        (JR/fset this :costFromStartP @l_costFromStart)
        (JR/fset this :costToEndP @l_costToGoal)
        (JR/invoke this :jm_setCalculatedTotalCost_0))
  this)

(defn jnew_2 [p_costFromStart p_costToGoal ]
  (let [o (JR/alloc 'PathFindingNodeCostInfo)] (jinit_2 o p_costFromStart p_costToGoal) o))

    
(defn jm_setCostToEnd_1 [this p_costToEnd]
  (let [ l_costToEnd (volatile! p_costToEnd)]
        (JR/fset this :costToEndP @l_costToEnd)))
(JR/signature 'PathFindingNodeCostInfo :jm_setCostToEnd_1 "J" 'jm_setCostToEnd_1)

    
(defn jm_setTotalCost_1 [this p_totalCost]
  (let [ l_totalCost (volatile! p_totalCost)]
        (JR/fset this :totalCostP @l_totalCost)))
(JR/signature 'PathFindingNodeCostInfo :jm_setTotalCost_1 "J" 'jm_setTotalCost_1)

    
(defn jm_setCalculatedTotalCost_0 [this]
  (let []
        (JR/fset this :totalCostP (JR/unchecked-add (JR/fget this :costFromStartP) (JR/fget this :costToEndP)))
        (if (> (JR/fget this :totalCostP) (JR/fget (JR/fget this :pathFindingNodeCostInfoData) :MAX_NODE_COST))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Max Cost Exceeded"))))))

    
(defn jm_setCostFromStart_1 [this p_cost]
  (let [ l_cost (volatile! p_cost)]
        (JR/fset this :costFromStartP @l_cost)))
(JR/signature 'PathFindingNodeCostInfo :jm_setCostFromStart_1 "J" 'jm_setCostFromStart_1)

    
(defn jm_addCostFromStart_1 [this p_cost]
  (let [ l_cost (volatile! p_cost)]
        (JR/fset this :costFromStartP (JR/unchecked-add (JR/fget this :costFromStartP) @l_cost))))
(JR/signature 'PathFindingNodeCostInfo :jm_addCostFromStart_1 "J" 'jm_addCostFromStart_1)

    
(defn jm_compareTo_1 [this p_pathFindingNodeCostInfo]
  (let [ l_pathFindingNodeCostInfo (volatile! p_pathFindingNodeCostInfo)](JR/method
        (if (< (JR/fget this :totalCostP) (JR/fget @l_pathFindingNodeCostInfo :totalCostP))
            (do
            (JR/jreturn (int (JR/unchecked-negate (JR/c2i 1)))))
            (if (> (JR/fget this :totalCostP) (JR/fget @l_pathFindingNodeCostInfo :totalCostP))
            (do
            (JR/jreturn 1))))
        0)))
(JR/signature 'PathFindingNodeCostInfo :jm_compareTo_1 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNodeCostInfo;" 'jm_compareTo_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :COLON_SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 "CostFromStart: ")
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/fget this :costFromStartP))
        (JR/invoke @l_stringBuffer :jm_append_1 " CostToEnd: ")
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/fget this :costToEndP))
        (JR/invoke @l_stringBuffer :jm_append_1 " TotalCost: ")
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/fget this :totalCostP))
        (JR/to-string-of @l_stringBuffer)))



