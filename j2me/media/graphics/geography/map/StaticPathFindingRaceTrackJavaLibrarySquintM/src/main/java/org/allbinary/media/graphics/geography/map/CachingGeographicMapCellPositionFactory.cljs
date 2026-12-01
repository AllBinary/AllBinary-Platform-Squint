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

(ns CachingGeographicMapCellPositionFactory (:require-macros [JR]))

(JR/register 'CachingGeographicMapCellPositionFactory 'BasicGeographicMapCellPositionFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface)]
        (BasicGeographicMapCellPositionFactory/jinit_1 this @l_geographicMapInterface) (jinitfields this))
  this)

(defn jnew_1 [p_geographicMapInterface ]
  (let [o (JR/alloc 'CachingGeographicMapCellPositionFactory)] (jinit_1 o p_geographicMapInterface) o))

    
(defn jm_createInstance_4 [this p_i_column p_i_row p_width p_height]
  (let [ l_i_column (volatile! p_i_column) l_i_row (volatile! p_i_row) l_width (volatile! p_width) l_height (volatile! p_height) l_hashtable (volatile! nil) l_cellPositionKey (volatile! nil) l_cellPositionCanBeNull (volatile! nil)]
        (vreset! l_hashtable (JR/scall 'GeographicMapCellPositionFactory :jm_getHashtable_0))
        (vreset! l_cellPositionKey (JR/scall 'CellPosition :jm_toStringColRow_2 @l_i_column @l_i_row))
        (vreset! l_cellPositionCanBeNull (JR/invoke @l_hashtable :jm_get_1 @l_cellPositionKey))
        (if (nil? @l_cellPositionCanBeNull)
            (do
            (vreset! l_cellPositionCanBeNull (JR/invoke (JR/fget this :geographicMapCellPositionFactoryInterface) :jm_getInstance_7 (JR/fget this :geographicMapInterface) @l_i_column @l_i_row (JR/invoke this :jm_getColumns_0) (JR/invoke this :jm_getRows_0) @l_width @l_height))
            (JR/aset* (JR/aget* (JR/fget this :geographicMapCellPositionArray) @l_i_row) @l_i_column @l_cellPositionCanBeNull)
            (JR/invoke @l_hashtable :jm_put_2 @l_cellPositionKey @l_cellPositionCanBeNull)))
        @l_cellPositionCanBeNull))
(JR/signature 'CachingGeographicMapCellPositionFactory :jm_createInstance_4 "IIII" 'jm_createInstance_4)



