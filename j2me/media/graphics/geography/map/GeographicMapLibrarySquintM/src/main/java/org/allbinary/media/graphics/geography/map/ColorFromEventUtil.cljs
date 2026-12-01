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
;; package org.allbinary.media.graphics.geography.map

(ns ColorFromEventUtil (:require-macros [JR]))

(JR/register 'ColorFromEventUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ColorFromEventUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :YELLOW nil)
  (JR/fdefault this :COLOR_INT 0)
    (JR/fset this :YELLOW (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :YELLOW))
    (JR/fset this :COLOR_INT (JR/invoke (JR/fget this :YELLOW) :jm_intValue_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ColorFromEventUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ColorFromEventUtil/jstatic_instance)))

    
(defn jm_getForegroundColor_1 [this p_gameCanvasInterface]
  (let [ l_gameCanvasInterface (volatile! p_gameCanvasInterface) l_color (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_foregroundBasicColor (volatile! nil)]
        (vreset! l_color (JR/fget this :YELLOW))
        (vreset! l_geographicMapCompositeInterface (JR/invoke @l_gameCanvasInterface :jm_getLayerManager_0))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (if (some? @l_geographicMapInterface)
            (do
            (vreset! l_foregroundBasicColor (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
            (vreset! l_color @l_foregroundBasicColor)))
        @l_color))
(JR/signature 'ColorFromEventUtil :jm_getForegroundColor_1 "Lorg/allbinary/game/displayable/canvas/AllBinaryGameCanvas;" 'jm_getForegroundColor_1)



