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

(ns GeographicMapCellHistory (:require-macros [JR]))

(JR/register 'GeographicMapCellHistory nil '[UpdateMyFontInterface])

(def jsv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY)
(defn jstatic_set_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY (JR/anew "Object" 1 0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :booleanFactory nil)
  (JR/fdefault this :list nil)
  (JR/fdefault this :visitedList nil)
  (JR/fdefault this :MISSED_INFO nil)
  (JR/fdefault this :animation nil)
  (JR/fdefault this :myFontProcessor nil)
  (JR/fdefault this :totalVisited 0)
  (JR/fdefault this :halfWidth 0)
  (JR/fdefault this :fontHeight 0)
  (JR/fdefault this :RED 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :booleanFactory (JR/scall 'BooleanFactory :jm_getInstance_0))
    (JR/fset this :MISSED_INFO "Missed")
    (JR/fset this :animation (TextAnimation/jnew_2 (JR/fget this :MISSED_INFO) (JR/scall 'AnimationBehavior :jm_getInstance_0)))
    (JR/fset this :myFontProcessor (UpdateMyFontProcessor/jnew_1 this))
    (JR/fset this :halfWidth 0)
    (JR/fset this :fontHeight 0)
    (JR/fset this :RED (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :RED) :jm_intValue_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :list (BasicArrayListD/jnew_0))
        (JR/fset this :visitedList (BasicArrayListD/jnew_0))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapCellHistory)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :fontHeight (JR/invoke @l_font :jm_getHeight_0))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'GeographicMapCellHistory :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_getTotalVisited_0 [this]
  (let []
        (JR/fget this :totalVisited)))

    
(defn jm_getTotalNotVisited_0 [this]
  (let []
        (int (JR/unchecked-subtract (JR/invoke this :jm_getSize_0) (JR/fget this :totalVisited)))))

    
(defn jm_getSize_0 [this]
  (let []
        (JR/invoke (JR/fget this :list) :jm_size_0)))

    
(defn jm_trackAll_1 [this p_list]
  (let [ l_list (volatile! p_list) l_size (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (JR/invoke (JR/fget this :list) :jm_ensureCapacity_1 @l_size)
        (JR/invoke (JR/fget this :visitedList) :jm_ensureCapacity_1 @l_size)
        (vreset! l_geographicMapCellPosition nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_geographicMapCellPosition (JR/invoke @l_list :jm_get_1 @l_index))
            (JR/invoke this :jm_track_1 @l_geographicMapCellPosition)))))
(JR/signature 'GeographicMapCellHistory :jm_trackAll_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_trackAll_1)

    
(defn jm_track_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (if (not (JR/invoke (JR/fget this :list) :jm_contains_1 @l_geographicMapCellPosition))
            (do
            (JR/invoke (JR/fget this :list) :jm_add_1 @l_geographicMapCellPosition)
            (JR/invoke (JR/fget this :visitedList) :jm_add_1 (JR/fget (JR/fget this :booleanFactory) :FALSE))))))
(JR/signature 'GeographicMapCellHistory :jm_track_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_track_1)

    
(defn jm_getTracked_0 [this]
  (let []
        (JR/fget this :list)))

    
(defn jm_getVisited_0 [this]
  (let []
        (JR/fget this :visitedList)))

    
(defn jm_getAfterIfNotLast_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_localList (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_localList (JR/fget this :list))
        (vreset! l_index (JR/invoke @l_localList :jm_indexOf_1 @l_geographicMapCellPosition))
        (if (> (JR/invoke @l_localList :jm_size_0) (int (JR/unchecked-add @l_index 1)))
            (do
            (JR/jreturn (JR/invoke @l_localList :jm_get_1 (int (JR/unchecked-add @l_index 1))))))
        @l_geographicMapCellPosition)))
(JR/signature 'GeographicMapCellHistory :jm_getAfterIfNotLast_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getAfterIfNotLast_1)

    
(defn jm_getFirstUnvisited_0 [this]
  (let [ l_localList (volatile! nil) l_localVisitedList (volatile! nil) l_size (volatile! nil) l_value (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_localList (JR/fget this :list))
        (vreset! l_localVisitedList (JR/fget this :visitedList))
        (vreset! l_size (JR/invoke @l_localVisitedList :jm_size_0))
        (vreset! l_value nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_value (JR/invoke (JR/fget this :visitedList) :jm_get_1 @l_index))
            (if (JR/eq @l_value (JR/fget (JR/fget this :booleanFactory) :FALSE))
                (do
                (JR/jreturn (JR/invoke @l_localList :jm_get_1 @l_index))))))
        (JR/invoke @l_localList :jm_get_1 0))))

    
(defn jm_getFirstUnvisitedIndex_0 [this]
  (let [ l_localVisitedList (volatile! nil) l_size (volatile! nil) l_value (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_localVisitedList (JR/fget this :visitedList))
        (vreset! l_size (JR/invoke @l_localVisitedList :jm_size_0))
        (vreset! l_value nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_value (JR/invoke (JR/fget this :visitedList) :jm_get_1 @l_index))
            (if (JR/eq @l_value (JR/fget (JR/fget this :booleanFactory) :FALSE))
                (do
                (JR/jreturn @l_index)))))
        0)))

    
(defn jm_getInPathButNotTracked_1 [this p_pathList]
  (let [ l_pathList (volatile! p_pathList) l_inPathButNotTrackedList (volatile! nil) l_localList (volatile! nil) l_size (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (vreset! l_inPathButNotTrackedList (BasicArrayListD/jnew_0))
        (vreset! l_localList (JR/fget this :list))
        (vreset! l_size (JR/invoke @l_pathList :jm_size_0))
        (vreset! l_geographicMapCellPosition nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_geographicMapCellPosition (JR/invoke @l_pathList :jm_get_1 @l_index))
            (if (not (JR/invoke @l_localList :jm_contains_1 @l_geographicMapCellPosition))
                (do
                (JR/invoke @l_inPathButNotTrackedList :jm_add_1 @l_geographicMapCellPosition)))))
        @l_inPathButNotTrackedList))
(JR/signature 'GeographicMapCellHistory :jm_getInPathButNotTracked_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_getInPathButNotTracked_1)

    
(defn jm_isVisited_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_index (volatile! nil) l_value (volatile! nil)](JR/method
        (vreset! l_index (JR/invoke (JR/fget this :list) :jm_indexOf_1 @l_geographicMapCellPosition))
        (if (not (== @l_index (int (JR/unchecked-negate (JR/c2i 1)))))
            (do
            (vreset! l_value (JR/invoke (JR/fget this :visitedList) :jm_get_1 @l_index))
            (if (JR/eq @l_value (JR/fget (JR/fget this :booleanFactory) :TRUE))
                (do
                (JR/jreturn true))))
            (do
            nil))
        false)))
(JR/signature 'GeographicMapCellHistory :jm_isVisited_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_isVisited_1)

    
(defn jm_visit_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_index (volatile! nil) l_value (volatile! nil) l_TRUE (volatile! nil)](JR/method
        (vreset! l_index (JR/invoke (JR/fget this :list) :jm_indexOf_1 @l_geographicMapCellPosition))
        (vreset! l_value nil)
        (if (not (== @l_index (int (JR/unchecked-negate (JR/c2i 1)))))
            (do
            (vreset! l_value (JR/invoke (JR/fget this :visitedList) :jm_get_1 @l_index))
            (vreset! l_TRUE (JR/fget (JR/fget this :booleanFactory) :TRUE))
            (if (not (JR/eq @l_value @l_TRUE))
                (do
                (JR/invoke (JR/fget this :visitedList) :jm_set_2 @l_index @l_TRUE)
                (JR/finc this :totalVisited 1 :int false)
                (JR/jreturn true))))
            (do
            nil))
        false)))
(JR/signature 'GeographicMapCellHistory :jm_visit_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_visit_1)

    
(defn jm_isAllVisited_0 [this]
  (let []
        (if (== (JR/fget this :totalVisited) (int (JR/unchecked-subtract (JR/invoke this :jm_getSize_0) 1)))
            (do
            true)
            (do
            false))))

    
(defn jm_isAllVisited2_0 [this]
  (let []
        (if (== (JR/fget this :totalVisited) (JR/invoke this :jm_getSize_0))
            (do
            true)
            (do
            false))))

    
(defn jm_isPortionVisited_1 [this p_basicDecimal]
  (let [ l_basicDecimal (volatile! p_basicDecimal) l_size (volatile! nil) l_numberRequired (volatile! nil) l_numberNotVisited (volatile! nil)]
        (vreset! l_size (JR/invoke this :jm_getSize_0))
        (vreset! l_numberRequired (JR/idiv (JR/ishl @l_size (JR/invoke @l_basicDecimal :jm_getScaledFactor_0)) (JR/i32 (JR/invoke @l_basicDecimal :jm_getUnscaled_0))))
        (vreset! l_numberNotVisited (int (JR/unchecked-subtract (int (JR/unchecked-subtract (JR/invoke this :jm_getSize_0) 1)) (JR/fget this :totalVisited))))
        (if (> (int (JR/unchecked-subtract @l_size @l_numberNotVisited)) @l_numberRequired)
            (do
            true)
            (do
            false))))
(JR/signature 'GeographicMapCellHistory :jm_isPortionVisited_1 "Lorg/allbinary/logic/math/BasicDecimal;" 'jm_isPortionVisited_1)

    
(defn jm_reset_0 [this]
  (let [ l_localVisitedList (volatile! nil) l_localFalseBoolean (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_localVisitedList (JR/fget this :visitedList))
        (vreset! l_localFalseBoolean (JR/fget (JR/fget this :booleanFactory) :FALSE))
        (vreset! l_size (JR/invoke @l_localVisitedList :jm_size_0))
        (do (vreset! l_index (int (JR/unchecked-subtract @l_size 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke @l_localVisitedList :jm_set_2 @l_index @l_localFalseBoolean)))
        (JR/fset this :totalVisited 0)))

    
(defn jm_paintNotVisitedRelativeToPoint_3 [this p_graphics p_tiledLayer p_point]
  (let [ l_graphics (volatile! p_graphics) l_tiledLayer (volatile! p_tiledLayer) l_point (volatile! p_point) l_x (volatile! nil) l_y (volatile! nil) l_height (volatile! nil)]
        (vreset! l_x (int (JR/unchecked-subtract (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_tiledLayer :jm_getXP_0))))
        (vreset! l_y (int (JR/unchecked-subtract (JR/invoke @l_point :jm_getY_0) (JR/invoke @l_tiledLayer :jm_getYP_0))))
        (if (== (JR/fget this :halfWidth) 0)
            (do
            (JR/fset this :halfWidth (JR/ishr (JR/invoke (JR/invoke @l_graphics :jm_getFont_0) :jm_stringWidth_1 (JR/fget this :MISSED_INFO)) 1))))
        (vreset! l_height (JR/imul 2 (JR/fget this :fontHeight)))
        (JR/invoke (JR/fget this :animation) :jm_paintXY_3 @l_graphics (int (JR/unchecked-add @l_x (JR/fget this :halfWidth))) (int (JR/unchecked-add @l_y @l_height)))))
(JR/signature 'GeographicMapCellHistory :jm_paintNotVisitedRelativeToPoint_3 "Ljavax/microedition/lcdui/Graphics;Lorg/allbinary/game/layer/AllBinaryTiledLayer;Lorg/allbinary/graphics/GPoint;" 'jm_paintNotVisitedRelativeToPoint_3)

    
(defn jm_paintNotVisited_2 [this p_graphics p_geographicMapInterface]
  (let [ l_graphics (volatile! p_graphics) l_geographicMapInterface (volatile! p_geographicMapInterface) l_localVisitedList (volatile! nil) l_size (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_isCellVisitedBoolean (volatile! nil) l_index (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 @l_graphics)
            (JR/invoke @l_graphics :jm_setColor_1 (JR/fget this :RED))
            (vreset! l_localVisitedList (JR/fget this :visitedList))
            (vreset! l_size (JR/invoke @l_localVisitedList :jm_size_0))
            (vreset! l_geographicMapCellPosition nil)
            (vreset! l_isCellVisitedBoolean nil)
            (do (vreset! l_index @l_size)
                (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
                (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
                (vreset! l_isCellVisitedBoolean (JR/invoke @l_localVisitedList :jm_get_1 @l_index))
                (if (not (JR/invoke @l_isCellVisitedBoolean :jm_booleanValue_0))
                    (do
                    (JR/invoke this :jm_paintNotVisitedRelativeToPoint_3 @l_graphics (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0)))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "paintNotVisited" @l_e)) :else (throw jt)))))))
(JR/signature 'GeographicMapCellHistory :jm_paintNotVisited_2 "Ljavax/microedition/lcdui/Graphics;Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_paintNotVisited_2)

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke (JR/fget this :list) :jm_clear_0)
        (JR/invoke (JR/fget this :visitedList) :jm_clear_0)
        (JR/fset this :totalVisited 0)))



