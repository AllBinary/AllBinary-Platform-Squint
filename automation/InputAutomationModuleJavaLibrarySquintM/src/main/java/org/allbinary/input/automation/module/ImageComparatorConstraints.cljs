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
;; package org.allbinary.input.automation.module

(ns ImageComparatorConstraints (:require-macros [JR]))

(JR/register 'ImageComparatorConstraints nil '[ImageComparatorConstraintsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :avoidVector nil)
  (JR/fdefault this :maxNonMatchingPixelDeltas 0)
  (JR/fdefault this :doImageComparisonEveryNthFrame 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_doImageComparisonEveryNthFrame]
  (let [ l_doImageComparisonEveryNthFrame (volatile! p_doImageComparisonEveryNthFrame)]
    nil (jinitfields this)
        (JR/fset this :doImageComparisonEveryNthFrame @l_doImageComparisonEveryNthFrame)
        (JR/invoke this :jm_setAvoidVector_1 (BasicArrayListD/jnew_0)))
  this)

(defn jnew_1 [p_doImageComparisonEveryNthFrame ]
  (let [o (JR/alloc 'ImageComparatorConstraints)] (jinit_1 o p_doImageComparisonEveryNthFrame) o))

    
(defn jm_getAvoidVector_0 [this]
  (let []
        (JR/fget this :avoidVector)))

    
(defn jm_isColorAllowed_3 [this p_frame p_point p_color]
  (let [ l_frame (volatile! p_frame) l_point (volatile! p_point) l_color (volatile! p_color)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'ImageComparatorConstraints :jm_isColorAllowed_3 "ILorg/allbinary/graphics/GPoint;Ljava/awt/Color;" 'jm_isColorAllowed_3)

    
(defn jm_isCollisionWithAvoidRectangles_1_oLjava_awt_Rectangle_ [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle) l_isCollsionWithAvoidRectangles (volatile! nil) l_avoidVector (volatile! nil) l_size (volatile! nil) l_avoidRectangle (volatile! nil) l_index (volatile! nil)]
        (vreset! l_isCollsionWithAvoidRectangles false)
        (vreset! l_avoidVector (JR/invoke this :jm_getAvoidVector_0))
        (vreset! l_size (JR/invoke @l_avoidVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_avoidRectangle (JR/invoke @l_avoidVector :jm_get_1 @l_index))
            (if (JR/scall 'RectangleCollisionUtil :jm_isCollision_2 @l_avoidRectangle @l_rectangle)
                (do
                (vreset! l_isCollsionWithAvoidRectangles true)))))
        @l_isCollsionWithAvoidRectangles))
(JR/signature 'ImageComparatorConstraints :jm_isCollisionWithAvoidRectangles_1 "Ljava/awt/Rectangle;" 'jm_isCollisionWithAvoidRectangles_1_oLjava_awt_Rectangle_)

(declare jm_isCollisionWithAvoidRectangles_1_oLjava_awt_Rectangle_ jm_isCollisionWithAvoidRectangles_1_oLorg_allbinary_graphics_GPoint_)
(defn jm_isCollisionWithAvoidRectangles_1 [& jargs]
  (JR/overload "jm_isCollisionWithAvoidRectangles_1" [["Ljava/awt/Rectangle;" jm_isCollisionWithAvoidRectangles_1_oLjava_awt_Rectangle_]["Lorg/allbinary/graphics/GPoint;" jm_isCollisionWithAvoidRectangles_1_oLorg_allbinary_graphics_GPoint_]] (rest jargs) jargs))

    
(defn jm_isCollisionWithAvoidRectangles_1_oLorg_allbinary_graphics_GPoint_ [this p_point]
  (let [ l_point (volatile! p_point) l_isCollsionWithAvoidRectangles (volatile! nil) l_avoidVector (volatile! nil) l_size (volatile! nil) l_avoidRectangle (volatile! nil) l_index (volatile! nil)]
        (vreset! l_isCollsionWithAvoidRectangles false)
        (vreset! l_avoidVector (JR/invoke this :jm_getAvoidVector_0))
        (vreset! l_size (JR/invoke @l_avoidVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor true false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_avoidRectangle (JR/invoke @l_avoidVector :jm_get_1 @l_index))
            (if (JR/scall 'RectangleCollisionUtil :jm_isCollision_2 @l_avoidRectangle @l_point)
                (do
                (vreset! l_isCollsionWithAvoidRectangles true)
                (JR/jbreak)))))
        @l_isCollsionWithAvoidRectangles))
(JR/signature 'ImageComparatorConstraints :jm_isCollisionWithAvoidRectangles_1 "Lorg/allbinary/graphics/GPoint;" 'jm_isCollisionWithAvoidRectangles_1_oLorg_allbinary_graphics_GPoint_)

    
(defn jm_setAvoidVector_1 [this p_avoidVector]
  (let [ l_avoidVector (volatile! p_avoidVector)]
        (JR/fset this :avoidVector @l_avoidVector)))
(JR/signature 'ImageComparatorConstraints :jm_setAvoidVector_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setAvoidVector_1)

    
(defn jm_getMaxNonMatchingPixelDeltas_0 [this]
  (let []
        (JR/fget this :maxNonMatchingPixelDeltas)))

    
(defn jm_setMaxNonMatchingPixelDeltas_1 [this p_maxNonMatchingPixelDeltas]
  (let [ l_maxNonMatchingPixelDeltas (volatile! p_maxNonMatchingPixelDeltas)]
        (JR/fset this :maxNonMatchingPixelDeltas @l_maxNonMatchingPixelDeltas)))
(JR/signature 'ImageComparatorConstraints :jm_setMaxNonMatchingPixelDeltas_1 "I" 'jm_setMaxNonMatchingPixelDeltas_1)

    
(defn jm_isFrameAllowed_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_remainder (volatile! nil)]
        (vreset! l_remainder (rem (int (JR/unchecked-add @l_frame 1)) (JR/fget this :doImageComparisonEveryNthFrame)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s " Frame: ") (JR/s @l_frame))) (JR/s " remainder: "))) (JR/s @l_remainder))) (JR/s " this.doImageComparisonEveryNthFrame: "))) (JR/s (JR/fget this :doImageComparisonEveryNthFrame))) this "isCollisionWithAvoidRectangles")
        (if (== @l_remainder 0)
            (do
            true)
            (do
            false))))
(JR/signature 'ImageComparatorConstraints :jm_isFrameAllowed_1 "I" 'jm_isFrameAllowed_1)

    
(defn jm_isImageValid_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'ImageComparatorConstraints :jm_isImageValid_1 "Ljava/awt/image/BufferedImage;" 'jm_isImageValid_1)

    
(defn jm_log_0 [this]
  (let [ l_avoidVector (volatile! nil) l_size (volatile! nil) l_avoidRectangle (volatile! nil) l_index (volatile! nil)]
        (vreset! l_avoidVector (JR/invoke this :jm_getAvoidVector_0))
        (vreset! l_size (JR/invoke @l_avoidVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_avoidRectangle (JR/invoke @l_avoidVector :jm_get_1 @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Avoid Rectangle: ") (JR/s @l_avoidRectangle)) this "log")))))



