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
;; package org.allbinary.animation.vector

(ns VectorCenterGenerator (:require-macros [JR]))

(JR/register 'VectorCenterGenerator nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :minX 0)
  (JR/fdefault this :minY 0)
  (JR/fdefault this :maxX 0)
  (JR/fdefault this :maxY 0)
  (JR/fdefault this :dx 0)
  (JR/fdefault this :dy 0)
  (JR/fdefault this :width 0)
  (JR/fdefault this :height 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :minX java.lang.Integer/MAX_VALUE)
    (JR/fset this :minY java.lang.Integer/MAX_VALUE)
    (JR/fset this :maxX java.lang.Integer/MIN_VALUE)
    (JR/fset this :maxY java.lang.Integer/MIN_VALUE)
    (JR/fset this :dx 0)
    (JR/fset this :dy 0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'VectorCenterGenerator)] (jinit_0 o) o))

    
(defn jm_calculate_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil) l_max (volatile! nil) l_middle (volatile! nil) l_commonLabels (volatile! nil) l_s (volatile! nil) l_currentMiddleX (volatile! nil) l_currentMiddleY (volatile! nil)]
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke @l_hashMap :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/invoke @l_hashMap :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
            (if (JR/eq (JR/invoke @l_item :jm_getName_0) (JR/scall 'LinesGraphicItem :jm_getStaticName_0))
                (do
                (JR/invoke this :jm_getInstance_1 (JR/invoke (JR/invoke @l_item :jm_getPointsInterface_0) :jm_getPoints_0))))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "minX: ") (JR/s (JR/fget this :minX)))) (JR/s " minY: "))) (JR/s (JR/fget this :minY)))) (JR/s " maxX: "))) (JR/s (JR/fget this :maxX)))) (JR/s " maxY: "))) (JR/s (JR/fget this :maxY))) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))
        (JR/invoke this :jm_setWidth_1 (int (JR/unchecked-subtract (JR/fget this :maxX) (JR/fget this :minX))))
        (JR/invoke this :jm_setHeight_1 (int (JR/unchecked-subtract (JR/fget this :maxY) (JR/fget this :minY))))
        (vreset! l_max (JR/invoke this :jm_getWidth_0))
        (if (> (JR/invoke this :jm_getHeight_0) @l_max)
            (do
            (vreset! l_max (JR/invoke this :jm_getHeight_0))))
        (vreset! l_middle (JR/idiv @l_max 2))
        (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
        (vreset! l_s (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget @l_commonLabels :WIDTH_LABEL)) :jm_appendint_1 (JR/invoke this :jm_getWidth_0)) :jm_append_1 (JR/fget @l_commonLabels :HEIGHT_LABEL)) :jm_appendint_1 (JR/invoke this :jm_getHeight_0)) :jm_append_1 " max: ") :jm_appendint_1 @l_max) :jm_append_1 " middle: ") :jm_appendint_1 @l_middle)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_s this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))
        (vreset! l_currentMiddleX (int (JR/unchecked-add (JR/fget this :minX) (JR/idiv (JR/invoke this :jm_getWidth_0) 2))))
        (vreset! l_currentMiddleY (int (JR/unchecked-add (JR/fget this :minY) (JR/idiv (JR/invoke this :jm_getHeight_0) 2))))
        (JR/fset this :dx (int (JR/unchecked-subtract @l_middle @l_currentMiddleX)))
        (JR/fset this :dy (int (JR/unchecked-subtract @l_middle @l_currentMiddleY)))))
(JR/signature 'VectorCenterGenerator :jm_calculate_1 "Ljava/util/HashMap;" 'jm_calculate_1)

    
(defn jm_transform_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_list (volatile! nil) l_newPoints (volatile! nil) l_index (volatile! nil)]
        (JR/invoke this :jm_calculate_1 @l_hashMap)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 " dx: ") :jm_appendint_1 (JR/fget this :dx)) :jm_append_1 " dy: ") :jm_appendint_1 (JR/fget this :dy))) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke @l_hashMap :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/invoke @l_hashMap :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
            (vreset! l_list (VectorCenterGenerator/jm_translate_3 (JR/invoke (JR/invoke @l_item :jm_getPointsInterface_0) :jm_getPoints_0) (JR/fget this :dx) (JR/fget this :dy)))
            (vreset! l_newPoints (Points/jnew_0))
            (JR/invoke @l_newPoints :jm_addPoints_1 @l_list)
            (JR/invoke @l_item :jm_setPointsInterface_1 @l_newPoints)))))
(JR/signature 'VectorCenterGenerator :jm_transform_1 "Ljava/util/HashMap;" 'jm_transform_1)

    
(defn jm_getInstance_1 [this p_pointVector]
  (let [ l_pointVector (volatile! p_pointVector) l_size (volatile! nil) l_point (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_size (JR/invoke @l_pointVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_point (JR/invoke @l_pointVector :jm_get_1 @l_index))
                (if (< (JR/invoke @l_point :jm_getX_0) (JR/fget this :minX))
                    (do
                    (JR/fset this :minX (JR/invoke @l_point :jm_getX_0))))
                (if (> (JR/invoke @l_point :jm_getX_0) (JR/fget this :maxX))
                    (do
                    (JR/fset this :maxX (JR/invoke @l_point :jm_getX_0))))
                (if (< (JR/invoke @l_point :jm_getY_0) (JR/fget this :minY))
                    (do
                    (JR/fset this :minY (JR/invoke @l_point :jm_getY_0))))
                (if (> (JR/invoke @l_point :jm_getY_0) (JR/fget this :maxY))
                    (do
                    (JR/fset this :maxY (JR/invoke @l_point :jm_getY_0)))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE) @l_e)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'VectorCenterGenerator :jm_getInstance_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_getInstance_1)

    
(defn jm_translate_3 [p_list p_x p_y]
  (let [this nil l_list (volatile! p_list) l_x (volatile! p_x) l_y (volatile! p_y) l_graphicsPipe (volatile! nil)]
        (vreset! l_graphicsPipe (BasicGraphicsPipeline/jnew_1 @l_list))
        (JR/invoke @l_graphicsPipe :jm_createMatrix_0)
        (JR/invoke @l_graphicsPipe :jm_translate_2 @l_x @l_y)
        (JR/invoke @l_graphicsPipe :jm_getMatrix_0)))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/fget this :width)))

    
(defn jm_setWidth_1 [this p_width]
  (let [ l_width (volatile! p_width)]
        (JR/fset this :width @l_width)))
(JR/signature 'VectorCenterGenerator :jm_setWidth_1 "I" 'jm_setWidth_1)

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/fget this :height)))

    
(defn jm_setHeight_1 [this p_height]
  (let [ l_height (volatile! p_height)]
        (JR/fset this :height @l_height)))
(JR/signature 'VectorCenterGenerator :jm_setHeight_1 "I" 'jm_setHeight_1)



