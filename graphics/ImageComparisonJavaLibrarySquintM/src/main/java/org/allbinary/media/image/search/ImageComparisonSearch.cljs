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
;; package org.allbinary.media.image.search

(ns ImageComparisonSearch (:require-macros [JR]))

(JR/register 'ImageComparisonSearch nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :isSameHeight false)
  (JR/fdefault this :isSameWidth false)
  (JR/fdefault this :pixelsThatMatch 0)
  (JR/fdefault this :pixelsIgnored 0)
  (JR/fdefault this :imageHeight 0)
  (JR/fdefault this :imageWidth 0)
  (JR/fdefault this :tolerance 0)
  (JR/fdefault this :nonMatchingPixelVector nil)
  (JR/fdefault this :bufferedImages nil)
  (JR/fdefault this :matchingPercent 0.0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :matchingPercent (JR/f32 (int (JR/unchecked-negate (JR/c2i 1)))))
  this)

    
(defn jinit_3 [this p_bufferedImage p_bufferedImage2 p_tolerance]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_bufferedImage2 (volatile! p_bufferedImage2) l_tolerance (volatile! p_tolerance) l_imageUtil (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :nonMatchingPixelVector (BasicArrayListD/jnew_0))
        (JR/invoke this :jm_setBufferedImages_1 (JR/anew "Object" 1 2))
        (JR/aset* (JR/invoke this :jm_getBufferedImages_0) 0 @l_bufferedImage)
        (JR/aset* (JR/invoke this :jm_getBufferedImages_0) 1 @l_bufferedImage2)
        (JR/fset this :imageHeight (JR/invoke @l_bufferedImage :jm_getHeight_0))
        (JR/fset this :imageWidth (JR/invoke @l_bufferedImage :jm_getWidth_0))
        (if (not (== (JR/invoke @l_bufferedImage :jm_getHeight_0) (JR/invoke @l_bufferedImage2 :jm_getHeight_0)))
            (do
            (JR/fset this :isSameHeight false)
            (if (> (JR/fget this :imageHeight) (JR/invoke @l_bufferedImage2 :jm_getHeight_0))
                (do
                (JR/fset this :imageHeight (JR/invoke @l_bufferedImage2 :jm_getHeight_0)))))
            (do
            (JR/fset this :isSameHeight true)))
        (if (not (== (JR/invoke @l_bufferedImage :jm_getWidth_0) (JR/invoke @l_bufferedImage2 :jm_getWidth_0)))
            (do
            (JR/fset this :isSameWidth false)
            (if (> (JR/fget this :imageWidth) (JR/invoke @l_bufferedImage2 :jm_getWidth_0))
                (do
                (JR/fset this :imageWidth (JR/invoke @l_bufferedImage2 :jm_getWidth_0)))))
            (do
            (JR/fset this :isSameWidth true)))
        (if (or (not (JR/fget this :isSameWidth)) (not (JR/fget this :isSameHeight)))
            (do
            (vreset! l_imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Images were not the same size? Most likely a resolution change." this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "1: ") (JR/s (JR/invoke @l_imageUtil :jm_toString_1 @l_bufferedImage))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "2: ") (JR/s (JR/invoke @l_imageUtil :jm_toString_1 @l_bufferedImage2))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_3 [p_bufferedImage p_bufferedImage2 p_tolerance ]
  (let [o (JR/alloc 'ImageComparisonSearch)] (jinit_3 o p_bufferedImage p_bufferedImage2 p_tolerance) o))

    
(defn jm_getMatchingPercent_0 [this]
  (let []
        (if (== (JR/fget this :matchingPercent) (JR/f32 (int (JR/unchecked-negate (JR/c2i 1)))))
            (do
            (JR/fset this :matchingPercent (/ (double (JR/f32 (JR/fget this :pixelsThatMatch))) (JR/f32 (JR/imul (JR/fget this :imageWidth) (JR/fget this :imageHeight)))))))
        (JR/fget this :matchingPercent)))

    
(defn jm_add_1 [this p_pixel]
  (let [ l_pixel (volatile! p_pixel)]
        (JR/invoke (JR/fget this :nonMatchingPixelVector) :jm_add_1 @l_pixel)))
(JR/signature 'ImageComparisonSearch :jm_add_1 "Lorg/allbinary/media/image/comparison/pixel/PixelDelta;" 'jm_add_1)

    
(defn jm_getNonMatchingPixelVector_0 [this]
  (let []
        (JR/fget this :nonMatchingPixelVector)))

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "ImageComparisonInfo: ") (JR/s " Number Of Matching Pixels: "))) (JR/s (JR/fget this :pixelsThatMatch)))) (JR/s "\nNumber Of Non-Matching Pixels: "))) (JR/s (JR/invoke (JR/invoke this :jm_getNonMatchingPixelVector_0) :jm_size_0)))) (JR/s "\nNumber Of Pixels Ignored: "))) (JR/s (JR/fget this :pixelsIgnored)))) (JR/s "\nMatching Percentage: "))) (JR/s (JR/invoke this :jm_getMatchingPercent_0)))))

    
(defn jm_getBufferedImages_0 [this]
  (let []
        (JR/fget this :bufferedImages)))

    
(defn jm_setBufferedImages_1 [this p_bufferedImages]
  (let [ l_bufferedImages (volatile! p_bufferedImages)]
        (JR/fset this :bufferedImages @l_bufferedImages)))
(JR/signature 'ImageComparisonSearch :jm_setBufferedImages_1 "[Ljava/awt/image/BufferedImage;" 'jm_setBufferedImages_1)

    
(defn jm_getTolerance_0 [this]
  (let []
        (JR/fget this :tolerance)))

    
(defn jm_setTolerance_1 [this p_tolerance]
  (let [ l_tolerance (volatile! p_tolerance)]
        (JR/fset this :tolerance @l_tolerance)))
(JR/signature 'ImageComparisonSearch :jm_setTolerance_1 "I" 'jm_setTolerance_1)



