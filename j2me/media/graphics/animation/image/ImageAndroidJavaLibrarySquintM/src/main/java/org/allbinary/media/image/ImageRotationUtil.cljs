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
  (JR/fdefault this :matrix nil)
  (JR/fdefault this :anchor 0)
    (JR/fset this :matrix (Matrix/jnew_0))
    (JR/fset this :anchor (JR/sget 'Anchor "TOP_LEFT"))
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

    
(defn jm_createRotatedImage_2 [this p_originalImage p_rotationInDegrees]
  (let [ l_originalImage (volatile! p_originalImage) l_rotationInDegrees (volatile! p_rotationInDegrees) l_image (volatile! nil) l_bitmap (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_canvas (volatile! nil)]
        (vreset! l_image (JR/invoke (JR/scall 'ImageCreationUtil :jm_getInstance_0) :jm_createImageWH_2 (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0)))
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_bitmap (JR/invoke @l_image :jm_getBitmap_0))
            (vreset! l_width (JR/invoke @l_bitmap :jm_getWidth_0))
            (vreset! l_height (JR/invoke @l_bitmap :jm_getHeight_0))
            (JR/invoke (JR/fget this :matrix) :jm_setRotate_3 (JR/f32 @l_rotationInDegrees) (JR/f32 (JR/ishr @l_width 1)) (JR/f32 (JR/ishr @l_height 1)))
            (vreset! l_canvas (JR/invoke @l_image :jm_getCanvas_0))
            (JR/invoke @l_canvas :jm_concat_1 (JR/fget this :matrix))
            (JR/invoke (JR/invoke @l_image :jm_getGraphics_0) :jm_drawImage_4 @l_originalImage 0 0 (JR/fget this :anchor))
            @l_image)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Mutable"))))))
(JR/signature 'ImageRotationUtil :jm_createRotatedImage_2 "Ljavax/microedition/lcdui/Image;I" 'jm_createRotatedImage_2)



