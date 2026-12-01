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
;; package org.allbinary.media.image

(ns ImageJ2SERotationUtil (:require-macros [JR]))

(JR/register 'ImageJ2SERotationUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageJ2SERotationUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageUtil nil)
  (JR/fdefault this :imageJ2SEUtil nil)
  (JR/fdefault this :TWO_PIE 0.0)
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
    (JR/fset this :imageJ2SEUtil (JR/scall 'ImageJ2SEUtil :jm_getInstance_0))
    (JR/fset this :TWO_PIE (* 2.0 java.lang.Math/PI))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageJ2SERotationUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageJ2SERotationUtil)] (jinit_0 o) o))

    
(defn jm_getRotatedImage_2 [this p_bufferedImage p_totalAngle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_totalAngle (volatile! p_totalAngle)]
        (JR/invoke this :jm_getRotatedImageRadians_2 @l_bufferedImage (/ (double (* (JR/fget this :TWO_PIE) (double (JR/c2i @l_totalAngle)))) 360.0))))
(JR/signature 'ImageJ2SERotationUtil :jm_getRotatedImage_2 "Ljava/awt/Image;I" 'jm_getRotatedImage_2)

    
(defn jm_getRotatedImageRadians_2 [this p_bufferedImage p_radians]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_radians (volatile! p_radians) l_newBufferedImage (volatile! nil)]
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_create_2 (JR/invoke @l_bufferedImage :jm_getWidth_1 nil) (JR/invoke @l_bufferedImage :jm_getHeight_1 nil)))
        (JR/invoke this :jm_drawRotatedImageRadians_4 @l_bufferedImage @l_newBufferedImage (JR/invoke @l_newBufferedImage :jm_createGraphics_0) @l_radians)))
(JR/signature 'ImageJ2SERotationUtil :jm_getRotatedImageRadians_2 "Ljava/awt/Image;D" 'jm_getRotatedImageRadians_2)

    
(defn jm_drawRotatedImageRadians_4 [this p_bufferedImage p_newBufferedImage p_g p_radians]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newBufferedImage (volatile! p_newBufferedImage) l_g (volatile! p_g) l_radians (volatile! p_radians)]
        (JR/invoke @l_g :jm_rotate_3 @l_radians (JR/div (JR/invoke @l_newBufferedImage :jm_getWidth_1 nil) 2) (JR/div (JR/invoke @l_newBufferedImage :jm_getHeight_1 nil) 2))
        (JR/invoke @l_g :jm_drawImage_6 @l_bufferedImage 0 0 (JR/invoke @l_bufferedImage :jm_getWidth_1 nil) (JR/invoke @l_bufferedImage :jm_getHeight_1 nil) nil)
        (JR/invoke @l_g :jm_dispose_0)
        @l_newBufferedImage))
(JR/signature 'ImageJ2SERotationUtil :jm_drawRotatedImageRadians_4 "Ljava/awt/Image;Ljava/awt/image/BufferedImage;Ljava/awt/Graphics2D;D" 'jm_drawRotatedImageRadians_4)

    
(defn jm_rotateImage_3 [this p_bufferedImage p_newBufferedImage p_totalAngle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newBufferedImage (volatile! p_newBufferedImage) l_totalAngle (volatile! p_totalAngle) l_g (volatile! nil)]
        (vreset! l_g (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (JR/invoke @l_g :jm_setBackground_1 (JR/fget (JR/fget this :imageJ2SEUtil) :TRANSPARENT_COLOR))
        (JR/invoke @l_g :jm_clearRect_4 0 0 (JR/invoke @l_newBufferedImage :jm_getWidth_0) (JR/invoke @l_newBufferedImage :jm_getHeight_0))
        (JR/invoke this :jm_drawRotatedImageRadians_4 @l_bufferedImage @l_newBufferedImage @l_g (/ (double (* (JR/fget this :TWO_PIE) (double (JR/c2i @l_totalAngle)))) 360.0))))
(JR/signature 'ImageJ2SERotationUtil :jm_rotateImage_3 "Ljava/awt/Image;Ljava/awt/image/BufferedImage;I" 'jm_rotateImage_3)

    
(defn jm_createRotatedImage_3 [this p_bufferedImage p_newBufferedImage p_totalAngle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newBufferedImage (volatile! p_newBufferedImage) l_totalAngle (volatile! p_totalAngle) l_g (volatile! nil)]
        (vreset! l_g (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (JR/invoke this :jm_drawRotatedImageRadians_4 @l_bufferedImage @l_newBufferedImage @l_g (/ (double (* (JR/fget this :TWO_PIE) (double (JR/c2i @l_totalAngle)))) 360.0))))
(JR/signature 'ImageJ2SERotationUtil :jm_createRotatedImage_3 "Ljava/awt/Image;Ljava/awt/image/BufferedImage;I" 'jm_createRotatedImage_3)

    
(defn jm_getRotatedImages_3 [this p_bufferedImage p_numberOfFrames p_totalAngle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_numberOfFrames (volatile! p_numberOfFrames) l_totalAngle (volatile! p_totalAngle) l_bufferedImageArray (volatile! nil) l_arc (volatile! nil) l_size (volatile! nil) l_radians (volatile! nil) l_index (volatile! nil)]
        (vreset! l_bufferedImageArray (JR/anew "Object" 1 @l_numberOfFrames))
        (vreset! l_arc (/ (double (* (JR/fget this :TWO_PIE) (double (JR/c2i @l_totalAngle)))) 360.0))
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_radians (* (/ (double @l_arc) (double (JR/c2i @l_size))) (double (JR/c2i @l_index))))
            (JR/aset* @l_bufferedImageArray @l_index (JR/invoke this :jm_getRotatedImageRadians_2 @l_bufferedImage @l_radians))))
        @l_bufferedImageArray))
(JR/signature 'ImageJ2SERotationUtil :jm_getRotatedImages_3 "Ljava/awt/Image;II" 'jm_getRotatedImages_3)

    
(defn jm_createSpriteImage_1 [this p_bufferedImageArray]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_columns (volatile! nil) l_rows (volatile! nil) l_size (volatile! nil) l_firstBufferedImage (volatile! nil) l_bufferedImage (volatile! nil) l_g (volatile! nil) l_columnIndex (volatile! nil) l_rowIndex (volatile! nil) l_nextBufferedImage (volatile! nil) l_index (volatile! nil)]
        (vreset! l_columns 9)
        (vreset! l_rows 0)
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (if (< @l_size @l_columns)
            (do
            (vreset! l_columns @l_size)))
        (vreset! l_rows (JR/idiv @l_size @l_columns))
        (if (not (== (rem @l_size @l_columns) 0))
            (do
            (JR/vinc l_rows 1 :int false)))
        (vreset! l_firstBufferedImage (JR/aget* @l_bufferedImageArray 0))
        (vreset! l_bufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_create_2 (* (JR/invoke @l_firstBufferedImage :jm_getWidth_1 nil) @l_columns) (* (JR/invoke @l_firstBufferedImage :jm_getHeight_1 nil) @l_rows)))
        (vreset! l_g (JR/invoke @l_bufferedImage :jm_createGraphics_0))
        (vreset! l_columnIndex 0)
        (vreset! l_rowIndex 0)
        (vreset! l_nextBufferedImage nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (and (not (== (JR/idiv @l_index 9) 0)) (== (rem @l_index 9) 0))
                (do
                (JR/vinc l_rowIndex 1 :int false)
                (vreset! l_columnIndex 0)))
            (vreset! l_nextBufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (JR/invoke @l_g :jm_drawImage_6 @l_nextBufferedImage (* (JR/invoke @l_nextBufferedImage :jm_getWidth_1 nil) @l_columnIndex) (* (JR/invoke @l_nextBufferedImage :jm_getHeight_1 nil) @l_rowIndex) (JR/invoke @l_nextBufferedImage :jm_getWidth_1 nil) (JR/invoke @l_nextBufferedImage :jm_getHeight_1 nil) nil)
            (JR/vinc l_columnIndex 1 :int false)))
        (JR/invoke @l_g :jm_dispose_0)
        @l_bufferedImage))
(JR/signature 'ImageJ2SERotationUtil :jm_createSpriteImage_1 "[Ljava/awt/image/BufferedImage;" 'jm_createSpriteImage_1)



