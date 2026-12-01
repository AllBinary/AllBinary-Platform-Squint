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

(ns SimplePathFinderGraphVisitorFactory (:require-macros [JR]))

(JR/register 'SimplePathFinderGraphVisitorFactory 'PathFinderGraphVisitorFactoryBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :edgeMinimum 0)
  (JR/fdefault this :minPathWeight 0)
  (JR/fdefault this :maxPathWeight 0)
  this)

    
(defn jinit_3 [this p_edgeMinimum p_minPathWeight p_maxPathWeight]
  (let [ l_edgeMinimum (volatile! p_edgeMinimum) l_minPathWeight (volatile! p_minPathWeight) l_maxPathWeight (volatile! p_maxPathWeight)]
    (PathFinderGraphVisitorFactoryBase/jinit_0 this) (jinitfields this)
        (JR/fset this :edgeMinimum @l_edgeMinimum)
        (JR/fset this :minPathWeight @l_minPathWeight)
        (JR/fset this :maxPathWeight @l_maxPathWeight))
  this)

(defn jnew_3 [p_edgeMinimum p_minPathWeight p_maxPathWeight ]
  (let [o (JR/alloc 'SimplePathFinderGraphVisitorFactory)] (jinit_3 o p_edgeMinimum p_minPathWeight p_maxPathWeight) o))

    
(defn jm_getInstance_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface)]
        (BasePathFinderGraphVisitor/jnew_4 @l_geographicMapInterface (JR/fget this :edgeMinimum) (JR/fget this :minPathWeight) (JR/fget this :maxPathWeight))))
(JR/signature 'SimplePathFinderGraphVisitorFactory :jm_getInstance_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_getInstance_1)



