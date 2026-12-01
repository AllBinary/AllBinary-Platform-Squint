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

(ns GeographicMapCellPositionFactory (:require-macros [JR]))

(JR/register 'GeographicMapCellPositionFactory 'GeographicMapCellPositionBaseFactory '[])

(def jsv_hashtable (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_hashtable [] (JR/ensure-init jclinit-state jclinit) @jsv_hashtable)
(defn jstatic_set_hashtable [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hashtable v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (GeographicMapCellPositionBaseFactory/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapCellPositionFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_commonStrings (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_geographicMapCellPositionFactoryCanBeNull (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_geographicMapCellPositionFactoryCanBeNull (JR/invoke (GeographicMapCellPositionFactory/jstatic_hashtable) :jm_get_1 (JR/invoke @l_allBinaryTiledLayer :jm_getDataId_0)))
        (if (nil? @l_geographicMapCellPositionFactoryCanBeNull)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Creating GeographicMapCellPositionFactory for TileLayer: ") :jm_appendint_1 (JR/invoke (JR/invoke @l_allBinaryTiledLayer :jm_getDataId_0) :jm_intValue_0))) this (JR/fget @l_commonStrings :GET_INSTANCE))
            (vreset! l_geographicMapCellPositionFactoryCanBeNull (BasicGeographicMapCellPositionFactory/jnew_1 @l_geographicMapInterface))
            (JR/invoke (GeographicMapCellPositionFactory/jstatic_hashtable) :jm_put_2 (JR/invoke @l_allBinaryTiledLayer :jm_getDataId_0) @l_geographicMapCellPositionFactoryCanBeNull)
            @l_geographicMapCellPositionFactoryCanBeNull)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Reusing GeographicMapCellPositionFactory for TileLayer: ") :jm_appendint_1 (JR/invoke (JR/invoke @l_allBinaryTiledLayer :jm_getDataId_0) :jm_intValue_0))) this (JR/fget @l_commonStrings :GET_INSTANCE))
            @l_geographicMapCellPositionFactoryCanBeNull))))
(JR/signature 'GeographicMapCellPositionFactory :jm_getInstance_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_getInstance_1)

    
(defn jm_getHashtable_0 []
  (let [this nil]
        (GeographicMapCellPositionFactory/jstatic_hashtable)))



