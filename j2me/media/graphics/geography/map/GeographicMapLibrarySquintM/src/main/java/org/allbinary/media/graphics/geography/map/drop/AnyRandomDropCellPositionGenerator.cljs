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
;; package org.allbinary.media.graphics.geography.map.drop

(ns AnyRandomDropCellPositionGenerator (:require-macros [JR]))

(JR/register 'AnyRandomDropCellPositionGenerator 'BaseDropCellPositionGenerator '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :list nil)
  (JR/fdefault this :geographicMapInterface nil)
    (JR/fset this :list (BasicArrayListD/jnew_0))
    (JR/fset this :geographicMapInterface (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
  this)

(defn jinit_0 [this]
  (BaseDropCellPositionGenerator/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AnyRandomDropCellPositionGenerator)] (jinit_0 o) o))

    
(defn jm_update_2 [this p_allBinaryGameLayerManager p_geographicMapInterface]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapInterface (volatile! p_geographicMapInterface) l_basicGeographicMapCellPositionFactory (volatile! nil) l_randomFactory (volatile! nil) l_tiledLayer (volatile! nil) l_total (volatile! nil) l_randomColumn (volatile! nil) l_randomRow (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (JR/fset this :geographicMapInterface @l_geographicMapInterface)
        (vreset! l_basicGeographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_randomFactory (JR/scall 'MyRandomFactory :jm_getInstance_0))
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_total (JR/imul (JR/invoke @l_tiledLayer :jm_getColumns_0) (JR/invoke @l_tiledLayer :jm_getRows_0)))
        (vreset! l_randomColumn 0)
        (vreset! l_randomRow 0)
        (vreset! l_geographicMapCellPosition nil)
        (do (vreset! l_index @l_total)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_randomColumn (JR/invoke @l_randomFactory :jm_getAbsoluteNextInt_1 (JR/invoke @l_tiledLayer :jm_getColumns_0)))
            (vreset! l_randomRow (JR/invoke @l_randomFactory :jm_getAbsoluteNextInt_1 (JR/invoke @l_tiledLayer :jm_getRows_0)))
            (vreset! l_geographicMapCellPosition (JR/invoke @l_basicGeographicMapCellPositionFactory :jm_getAt_2 @l_randomColumn @l_randomRow))
            (if (JR/invoke this :jm_isDropAllowedAt_1 @l_geographicMapCellPosition)
                (do
                (JR/invoke (JR/fget this :list) :jm_add_1 @l_geographicMapCellPosition)))))))
(JR/signature 'AnyRandomDropCellPositionGenerator :jm_update_2 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_update_2)

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager)]
        nil))
(JR/signature 'AnyRandomDropCellPositionGenerator :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)



