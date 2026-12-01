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

(ns GeographicMapCellHistoryProgress (:require-macros [JR]))

(JR/register 'GeographicMapCellHistoryProgress 'GeographicMapCellHistoryProgressBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :totalVisitedArray nil)
  (JR/fdefault this :geographicMapCellHistoryArray nil)
    (JR/fset this :totalVisitedArray (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_INT_ARRAY))
    (JR/fset this :geographicMapCellHistoryArray (JR/sget 'GeographicMapCellHistory "NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY"))
  this)

    
(defn jinit_1 [this p_geographicMapCellHistoryArray]
  (let [ l_geographicMapCellHistoryArray (volatile! p_geographicMapCellHistoryArray)]
    (GeographicMapCellHistoryProgressBase/jinit_0 this) (jinitfields this)
        (JR/fset this :geographicMapCellHistoryArray @l_geographicMapCellHistoryArray)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_1 [p_geographicMapCellHistoryArray ]
  (let [o (JR/alloc 'GeographicMapCellHistoryProgress)] (jinit_1 o p_geographicMapCellHistoryArray) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/fset this :totalVisitedArray (JR/anew "INT" 1 (JR/alen (JR/fget this :geographicMapCellHistoryArray))))))

    
(defn jm_isAnyProgress_0 [this]
  (let [ l_isProgressing (volatile! nil) l_size (volatile! nil) l_currentTotalVisited (volatile! nil) l_totalVisited (volatile! nil) l_index (volatile! nil)]
        (vreset! l_isProgressing false)
        (vreset! l_size (JR/alen (JR/fget this :geographicMapCellHistoryArray)))
        (vreset! l_currentTotalVisited 0)
        (vreset! l_totalVisited 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_totalVisited (JR/invoke (JR/aget* (JR/fget this :geographicMapCellHistoryArray) @l_index) :jm_getTotalVisited_0))
            (vreset! l_currentTotalVisited (JR/aget* (JR/fget this :totalVisitedArray) @l_index))
            (if (< @l_currentTotalVisited @l_totalVisited)
                (do
                (vreset! l_isProgressing true)
                (JR/aset* (JR/fget this :totalVisitedArray) @l_index @l_totalVisited)))))
        @l_isProgressing))



