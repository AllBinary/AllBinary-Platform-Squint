;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot  
;; Generated Code Do Not Modify
;; package org.allbinary.game.layer

(ns FakeLayerManager (:require-macros [JR]))

(JR/register 'FakeLayerManager 'AllBinaryGameLayerManager '[GeographicMapCompositeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :geographicMapInterfaceArray nil)
  (JR/fdefault this :cachedGeographicMapCellTypes nil)
    (JR/fset this :geographicMapInterfaceArray (JR/sget 'BasicGeographicMap "NULL_BASIC_GEOGRAPHIC_MAP_ARRAY"))
    (JR/fset this :cachedGeographicMapCellTypes (JR/sget 'GeographicMapCellType "NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY"))
  this)

    
(defn jinit_1 [this p_gameInfo]
  (let [ l_gameInfo (volatile! p_gameInfo)]
        (AllBinaryGameLayerManager/jinit_3 this (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :BLACK) (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE) @l_gameInfo) (jinitfields this))
  this)

(defn jnew_1 [p_gameInfo ]
  (let [o (JR/alloc 'FakeLayerManager)] (jinit_1 o p_gameInfo) o))

    
(defn jm_getGeographicMapInterface_0 [this]
  (let []
        (JR/fget this :geographicMapInterfaceArray)))

    
(defn jm_setGeographicMapInterface_1 [this p_geographicMapInterfaceArray]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray)]
        (JR/fset this :geographicMapInterfaceArray @l_geographicMapInterfaceArray)
        (JR/fset this :cachedGeographicMapCellTypes (JR/anew "Object" 1 (JR/alen (JR/fget this :geographicMapInterfaceArray))))))
(JR/signature 'FakeLayerManager :jm_setGeographicMapInterface_1 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_setGeographicMapInterface_1)

    
(defn jm_geographicMapCellTypeArray_0 [this]
  (let []
        (JR/fget this :cachedGeographicMapCellTypes)))



