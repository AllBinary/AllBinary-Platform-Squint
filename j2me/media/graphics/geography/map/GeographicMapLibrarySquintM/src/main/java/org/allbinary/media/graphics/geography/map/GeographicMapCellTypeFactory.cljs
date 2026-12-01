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

(ns GeographicMapCellTypeFactory (:require-macros [JR]))

(JR/register 'GeographicMapCellTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GeographicMapCellTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :geographicMapCellTypeArray nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :geographicMapCellTypeArray (JR/anew "Object" 1 512))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapCellTypeFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GeographicMapCellTypeFactory/jstatic_instance)))

    
(defn jm_get_1 [this p_type]
  (let [ l_type (volatile! p_type)]
        (JR/aget* (JR/fget this :geographicMapCellTypeArray) @l_type)))
(JR/signature 'GeographicMapCellTypeFactory :jm_get_1 "I" 'jm_get_1)

    
(defn jm_getGeographicMapCellTypeArray_0 [this]
  (let []
        (JR/fget this :geographicMapCellTypeArray)))

    
(defn jm_getStartType_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getEndType_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getEmptyType_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isPath_1 [this p_cellType]
  (let [ l_cellType (volatile! p_cellType)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'GeographicMapCellTypeFactory :jm_isPath_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_isPath_1)



