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

(ns BasicGeographicMapCellPositionFactory (:require-macros [JR]))

(JR/register 'BasicGeographicMapCellPositionFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :geographicMapCellPositionArray nil)
  (JR/fdefault this :geographicMapInterface nil)
  (JR/fdefault this :geographicMapCellPositionFactoryInterface nil)
  (JR/fdefault this :columns 0)
  (JR/fdefault this :rows 0)
  (JR/fdefault this :tiledLayer nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface)]
    nil (jinitfields this)
        (JR/fset this :geographicMapInterface @l_geographicMapInterface)
        (JR/fset this :geographicMapCellPositionFactoryInterface (JR/invoke (JR/fget this :geographicMapInterface) :jm_getGeographicMapCellPositionFactoryInterface_0))
        (JR/fset this :tiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (JR/fset this :columns (JR/invoke (JR/fget this :tiledLayer) :jm_getColumns_0))
        (JR/fset this :rows (JR/invoke (JR/fget this :tiledLayer) :jm_getRows_0))
        (JR/fset this :geographicMapCellPositionArray (JR/anew "Object" 2 (JR/fget this :rows) (JR/fget this :columns)))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_1 [p_geographicMapInterface ]
  (let [o (JR/alloc 'BasicGeographicMapCellPositionFactory)] (jinit_1 o p_geographicMapInterface) o))

    
(defn jm_init_0 [this]
  (let [ l_tiledLayer (volatile! nil) l_columns (volatile! nil) l_rows (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_row (volatile! nil) l_column (volatile! nil)]
        (vreset! l_tiledLayer (JR/fget this :tiledLayer))
        (vreset! l_columns (JR/invoke this :jm_getColumns_0))
        (vreset! l_rows (JR/invoke this :jm_getRows_0))
        (vreset! l_width (JR/invoke @l_tiledLayer :jm_getCellWidth_0))
        (vreset! l_height (JR/invoke @l_tiledLayer :jm_getCellHeight_0))
        (do (vreset! l_column 0)
            (JR/jfor false false (< @l_column @l_columns) (do (JR/vinc l_column 1 :int false))
            (do (vreset! l_row 0)
                (JR/jfor false false (< @l_row @l_rows) (do (JR/vinc l_row 1 :int false))
                (JR/invoke this :jm_createInstance_4 @l_column @l_row @l_width @l_height)))))))

    
(defn jm_visit_1 [this p_geographicMapCelPositionFactoryInitVisitorInterface]
  (let [ l_geographicMapCelPositionFactoryInitVisitorInterface (volatile! p_geographicMapCelPositionFactoryInitVisitorInterface) l_tiledLayer (volatile! nil) l_columns (volatile! nil) l_rows (volatile! nil) l_cellPosition (volatile! nil) l_row (volatile! nil) l_column (volatile! nil) l_commonSeps (volatile! nil) l_e (volatile! nil)]
        (vreset! l_tiledLayer (JR/fget this :tiledLayer))
        (vreset! l_columns (JR/invoke this :jm_getColumns_0))
        (vreset! l_rows (JR/invoke this :jm_getRows_0))
        (try (do
            (vreset! l_cellPosition nil)
            (do (vreset! l_column 0)
                (JR/jfor false false (< @l_column @l_columns) (do (JR/vinc l_column 1 :int false))
                (do (vreset! l_row 0)
                    (JR/jfor false false (< @l_row @l_rows) (do (JR/vinc l_row 1 :int false))
                    (vreset! l_cellPosition (JR/invoke this :jm_getAt_2 @l_column @l_row))
                    (JR/invoke @l_geographicMapCelPositionFactoryInitVisitorInterface :jm_visit_2 @l_tiledLayer @l_cellPosition))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_OPEN)) :jm_appendint_1 @l_rows) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_CLOSE)) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_OPEN)) :jm_appendint_1 @l_columns) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_CLOSE))) this "visit" @l_e)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'BasicGeographicMapCellPositionFactory :jm_visit_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPositionFactoryInitVisitorInterface;" 'jm_visit_1)

    
(defn jm_getAt_2 [this p_i_column p_i_row]
  (let [ l_i_column (volatile! p_i_column) l_i_row (volatile! p_i_row)]
        (JR/aget* (JR/aget* (JR/fget this :geographicMapCellPositionArray) @l_i_row) @l_i_column)))
(JR/signature 'BasicGeographicMapCellPositionFactory :jm_getAt_2 "II" 'jm_getAt_2)

    
(defn jm_getInstance_1 [this p_anotherMapGeographicMapCellPosition]
  (let [ l_anotherMapGeographicMapCellPosition (volatile! p_anotherMapGeographicMapCellPosition)]
        (JR/invoke this :jm_getAt_2 (JR/invoke @l_anotherMapGeographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_anotherMapGeographicMapCellPosition :jm_getRow_0))))
(JR/signature 'BasicGeographicMapCellPositionFactory :jm_getInstance_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getInstance_1)

    
(defn jm_createInstance_4 [this p_i_column p_i_row p_width p_height]
  (let [ l_i_column (volatile! p_i_column) l_i_row (volatile! p_i_row) l_width (volatile! p_width) l_height (volatile! p_height) l_cellPositionCanBeNull (volatile! nil)]
        (vreset! l_cellPositionCanBeNull (JR/aget* (JR/aget* (JR/fget this :geographicMapCellPositionArray) @l_i_row) @l_i_column))
        (if (nil? @l_cellPositionCanBeNull)
            (do
            (vreset! l_cellPositionCanBeNull (JR/invoke (JR/fget this :geographicMapCellPositionFactoryInterface) :jm_getInstance_7 (JR/fget this :geographicMapInterface) @l_i_column @l_i_row (JR/fget this :columns) (JR/fget this :rows) @l_width @l_height))
            (JR/aset* (JR/aget* (JR/fget this :geographicMapCellPositionArray) @l_i_row) @l_i_column @l_cellPositionCanBeNull)))
        @l_cellPositionCanBeNull))
(JR/signature 'BasicGeographicMapCellPositionFactory :jm_createInstance_4 "IIII" 'jm_createInstance_4)

    
(defn jm_getColumns_0 [this]
  (let []
        (JR/fget this :columns)))

    
(defn jm_getRows_0 [this]
  (let []
        (JR/fget this :rows)))



