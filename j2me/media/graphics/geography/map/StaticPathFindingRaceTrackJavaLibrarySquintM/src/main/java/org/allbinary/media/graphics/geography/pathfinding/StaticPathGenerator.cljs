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
;; package org.allbinary.media.graphics.geography.pathfinding

(ns StaticPathGenerator (:require-macros [JR]))

(JR/register 'StaticPathGenerator nil '[PathGeneratorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicArrayListUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/scall 'PreLogUtil :jm_put_3 "Using Static Path Finding" this (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :CONSTRUCTOR)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StaticPathGenerator)] (jinit_0 o) o))

    
(defn jm_init_2 [this p_geographicMapInterface p_totalPaths]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_totalPaths (volatile! p_totalPaths)]
        nil))
(JR/signature 'StaticPathGenerator :jm_init_2 "Ljava/lang/Object;I" 'jm_init_2)

    
(defn jm_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2 [this p_geographicMapCellPositionFactory p_pathList]
  (let [ l_geographicMapCellPositionFactory (volatile! p_geographicMapCellPositionFactory) l_pathList (volatile! p_pathList) l_list (volatile! nil) l_size (volatile! nil) l_basicGeographicMapCellPosition (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (vreset! l_list (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_pathList :jm_size_0))
        (vreset! l_basicGeographicMapCellPosition nil)
        (vreset! l_geographicMapCellPosition nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_basicGeographicMapCellPosition (JR/invoke @l_pathList :jm_get_1 @l_index))
            (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (JR/invoke @l_basicGeographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_basicGeographicMapCellPosition :jm_getRow_0)))
            (JR/invoke @l_list :jm_add_1 @l_geographicMapCellPosition)))
        @l_list))
(JR/signature 'StaticPathGenerator :jm_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMapCellPositionFactory;Lorg/allbinary/util/BasicArrayList;" 'jm_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2)

    
(defn jm_createList_4 [this p_geographicMapInterface p_geographicMapCellHistory p_pathFindingInfo p_totalPaths]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_pathFindingInfo (volatile! p_pathFindingInfo) l_totalPaths (volatile! p_totalPaths) l_commonStrings (volatile! nil) l_pathCacheFactory (volatile! nil) l_mapIdInteger (volatile! nil) l_list (volatile! nil) l_smallIntegerSingletonFactory (volatile! nil) l_geographicMapCellPositionFactory (volatile! nil) l_id (volatile! nil) l_basicList (volatile! nil) l_size (volatile! nil) l_pathList (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (try (do
            (vreset! l_pathCacheFactory (JR/scall 'PathCacheFactory :jm_getInstance_0))
            (vreset! l_mapIdInteger (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getDataId_0))
            (vreset! l_list (JR/invoke @l_pathCacheFactory :jm_getOrCreate_1 @l_mapIdInteger))
            (if (JR/eq @l_list (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))
                (do
                (vreset! l_list (BasicArrayListD/jnew_0))
                (vreset! l_smallIntegerSingletonFactory (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0))
                (vreset! l_geographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
                (vreset! l_id (int (JR/unchecked-add (JR/fget (JR/scall 'PathData :jm_getInstance_0) :OFFSET) (JR/invoke @l_mapIdInteger :jm_intValue_0))))
                (vreset! l_basicList (JR/invoke @l_pathCacheFactory :jm_getOrCreate_1 (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 @l_id)))
                (vreset! l_size (JR/invoke @l_basicList :jm_size_0))
                (vreset! l_pathList nil)
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_pathList (JR/invoke this :jm_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2 @l_geographicMapCellPositionFactory (JR/invoke @l_basicList :jm_get_1 @l_index)))
                    (JR/invoke @l_list :jm_add_1 @l_pathList)))
                (JR/invoke @l_pathCacheFactory :jm_add_2 @l_mapIdInteger @l_list)
                (JR/invoke @l_pathCacheFactory :jm_remove_1 (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 @l_id))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Using Cached Path(s): ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_list))) this (JR/fget @l_commonStrings :GET_INSTANCE))
            (JR/jreturn @l_list))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)
            (JR/jreturn (BasicArrayListD/jnew_0))) :else (throw jt))))))))
(JR/signature 'StaticPathGenerator :jm_createList_4 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;I" 'jm_createList_4)



