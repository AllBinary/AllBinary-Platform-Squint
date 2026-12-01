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
  (JR/fdefault this :imageSwtRotationUtil nil)
  (JR/fdefault this :features nil)
    (JR/fset this :imageSwtRotationUtil (JR/scall 'ImageSwtRotationUtil :jm_getInstance_0))
    (JR/fset this :features (JR/scall 'Features :jm_getInstance_0))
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
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_totalAngle (volatile! p_totalAngle) l_originalImage2 (volatile! nil) l_openGLESImage (volatile! nil) l_originalSwtImage (volatile! nil) l_gc (volatile! nil) l_copySwtImage (volatile! nil) l_swtImage (volatile! nil)](JR/method
        (vreset! l_originalImage2 @l_originalImage)
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))
            (do
            (if (>= (JR/invoke @l_image :jm_getType_0) (JR/sget 'OpenGLESImage "TYPE"))
                (do
                (vreset! l_openGLESImage (JR/scall 'SwtOpenGLESImageBridge :jm_getOpenGLESImage_1 @l_image))
                (JR/fset (JR/fget @l_openGLESImage :openGLESImageProperties) :angle @l_totalAngle)
                (JR/jreturn))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (str (JR/s (str (JR/s "OpenGL but image is: ") (JR/s @l_image))) (JR/s " type: "))) (JR/s (JR/invoke @l_image :jm_getType_0))) this "rotateImage")))))
        (vreset! l_originalSwtImage (JR/invoke @l_originalImage2 :jm_getImage_0))
        (vreset! l_gc nil)
        (vreset! l_copySwtImage nil)
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_swtImage @l_image)
            (vreset! l_copySwtImage (JR/invoke @l_swtImage :jm_getImage_0))
            (vreset! l_gc (JR/invoke @l_swtImage :jm_getGc_0))
            (JR/invoke (JR/fget this :imageSwtRotationUtil) :jm_rotateImage_4 @l_originalSwtImage @l_copySwtImage @l_gc @l_totalAngle))
            (do
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "No rotation for: ") (JR/s (JR/to-string-of @l_image))) this "rotateImage"))))))
(JR/signature 'ImageRotationUtil :jm_rotateImage_3 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;I" 'jm_rotateImage_3)

    
(defn jm_createRotatedImage_2 [this p_originalImage p_rotationInDegrees]
  (let [ l_originalImage (volatile! p_originalImage) l_rotationInDegrees (volatile! p_rotationInDegrees)]
        @l_originalImage))
(JR/signature 'ImageRotationUtil :jm_createRotatedImage_2 "Ljavax/microedition/lcdui/Image;I" 'jm_createRotatedImage_2)



