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
;; package org.allbinary.graphics.j2me.workarea.canvas

(ns Grid (:require-macros [JR]))

(JR/register 'Grid nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :grid nil)
  (JR/fdefault this :isGridOn false)
  (JR/fdefault this :isGridPossible false)
  (JR/fdefault this :zoom 0)
  (JR/fdefault this :isChanged false)
    (JR/fset this :isGridOn true)
    (JR/fset this :isGridPossible false)
    (JR/fset this :zoom 3)
    (JR/fset this :isChanged true)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Grid)] (jinit_0 o) o))

    
(defn jinit_1 [this p_grid]
  (let [ l_grid (volatile! p_grid)]
    nil (jinitfields this)
        (JR/fset this :grid (JR/fget @l_grid :grid))
        (JR/invoke this :jm_showGrid_1 (JR/fget @l_grid :isGridOn))
        (JR/fset this :isGridPossible (JR/fget @l_grid :isGridPossible))
        (JR/invoke this :jm_setZoom_1 (JR/invoke @l_grid :jm_getZoom_0)))
  this)

(defn jnew_1 [p_grid ]
  (let [o (JR/alloc 'Grid)] (jinit_1 o p_grid) o))

    
(defn jm_isGridOn_0 [this]
  (let []
        (JR/fget this :isGridOn)))

    
(defn jm_isGridPossible_0 [this]
  (let []
        (JR/fget this :isGridPossible)))

    
(defn jm_getGrid_0 [this]
  (let []
        (JR/fget this :grid)))

    
(defn jm_getZoom_0 [this]
  (let []
        (JR/fget this :zoom)))

    
(defn jm_showGrid_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :isGridOn @l_value)))
(JR/signature 'Grid :jm_showGrid_1 "Z" 'jm_showGrid_1)

    
(defn jm_setZoom_1 [this p_zoom]
  (let [ l_zoom (volatile! p_zoom)]
        (JR/fset this :zoom @l_zoom)
        (if (< (JR/fget this :zoom) 1)
            (do
            (vreset! l_zoom 1)))
        (JR/fset this :isChanged true)))
(JR/signature 'Grid :jm_setZoom_1 "I" 'jm_setZoom_1)



