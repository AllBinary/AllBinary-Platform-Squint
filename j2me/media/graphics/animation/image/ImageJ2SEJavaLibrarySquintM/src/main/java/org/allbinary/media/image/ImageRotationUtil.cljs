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

(ns ImageRotationUtil (:require-macros [JR]))

(JR/register 'ImageRotationUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageRotationUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageJ2SERotationUtil nil)
    (JR/fset this :imageJ2SERotationUtil (JR/scall 'ImageJ2SERotationUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageRotationUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageRotationUtil)] (jinit_0 o) o))

    
(defn jm_rotateImage_3 [this p_originalImage p_image p_totalAngle]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_totalAngle (volatile! p_totalAngle) l_j2seImage (volatile! nil) l_newBufferedImage (volatile! nil) l_originalAwtImage (volatile! nil) l_originalJ2SEImage (volatile! nil)]
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_j2seImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_j2seImage :jm_getImage_0))
            (vreset! l_originalAwtImage nil)
            (if (JR/invoke @l_originalImage :jm_isMutable_0)
                (do
                (vreset! l_originalJ2SEImage @l_originalImage)
                (vreset! l_originalAwtImage (JR/invoke @l_originalJ2SEImage :jm_getImage_0)))
                (do
                (vreset! l_originalJ2SEImage @l_originalImage)
                (vreset! l_originalAwtImage (JR/invoke @l_originalJ2SEImage :jm_getImage_0))))
            (JR/invoke (JR/fget this :imageJ2SERotationUtil) :jm_rotateImage_3 @l_originalAwtImage @l_newBufferedImage @l_totalAngle))
            (do
            (JR/scall 'PreLogUtil :jm_putOE_4 "Not Mutable" this "getRotatedImage" (JR/jvm-new java.lang.Exception))))))
(JR/signature 'ImageRotationUtil :jm_rotateImage_3 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;I" 'jm_rotateImage_3)

    
(defn jm_createRotatedImage_2 [this p_originalImage p_rotationInDegrees]
  (let [ l_originalImage (volatile! p_originalImage) l_rotationInDegrees (volatile! p_rotationInDegrees) l_image (volatile! nil) l_originalAwtImage (volatile! nil) l_originalJ2SEImage (volatile! nil) l_j2seImage (volatile! nil) l_newBufferedImage (volatile! nil) l_bufferedImage (volatile! nil)]
        (vreset! l_image (JR/invoke (JR/scall 'ImageCreationUtil :jm_getInstance_0) :jm_createImageWH_2 (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0)))
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_originalAwtImage nil)
            (if (JR/invoke @l_originalImage :jm_isMutable_0)
                (do
                (vreset! l_originalJ2SEImage @l_originalImage)
                (vreset! l_originalAwtImage (JR/invoke @l_originalJ2SEImage :jm_getImage_0)))
                (do
                (vreset! l_originalJ2SEImage @l_originalImage)
                (vreset! l_originalAwtImage (JR/invoke @l_originalJ2SEImage :jm_getImage_0))))
            (vreset! l_j2seImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_j2seImage :jm_getImage_0))
            (vreset! l_bufferedImage (JR/invoke (JR/fget this :imageJ2SERotationUtil) :jm_createRotatedImage_3 @l_originalAwtImage @l_newBufferedImage @l_rotationInDegrees))
            @l_image)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Mutable"))))))
(JR/signature 'ImageRotationUtil :jm_createRotatedImage_2 "Ljavax/microedition/lcdui/Image;I" 'jm_createRotatedImage_2)



