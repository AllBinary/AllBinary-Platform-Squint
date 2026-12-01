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

(ns GeographicMapCellType (:require-macros [JR]))

(JR/register 'GeographicMapCellType nil '[])

(def jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY (atom nil))
(def jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY)
(defn jstatic_set_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY v))
(defn jstatic_NULL_GEOGRAPHIC_MAP_CELL_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE)
(defn jstatic_set_NULL_GEOGRAPHIC_MAP_CELL_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY (JR/anew "Object" 1 0))
    (reset! jsv_NULL_GEOGRAPHIC_MAP_CELL_TYPE (GeographicMapCellType/jnew_2 java.lang.Integer/MIN_VALUE 0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :type 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_type p_reset]
  (let [ l_type (volatile! p_type) l_reset (volatile! p_reset) l_geographicMapCellTypeFactory (volatile! nil) l_geographicMapCellTypeArray (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :type @l_type)
        (if (not (== @l_type java.lang.Integer/MIN_VALUE))
            (do
            (vreset! l_geographicMapCellTypeFactory (JR/scall 'GeographicMapCellTypeFactory :jm_getInstance_0))
            (vreset! l_geographicMapCellTypeArray (JR/invoke @l_geographicMapCellTypeFactory :jm_getGeographicMapCellTypeArray_0))
            (if (or (nil? (JR/aget* @l_geographicMapCellTypeArray @l_type)) (== @l_reset 1))
                (do
                (JR/aset* @l_geographicMapCellTypeArray @l_type this))
                (do
                (if (not (== @l_reset (int (JR/unchecked-negate (JR/c2i 1)))))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.RuntimeException)))))))))
  this)

(defn jnew_2 [p_type p_reset ]
  (let [o (JR/alloc 'GeographicMapCellType)] (jinit_2 o p_type p_reset) o))

    
(defn jm_getType_0 [this]
  (let []
        (JR/fget this :type)))

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 (JR/fget this :type)))))



