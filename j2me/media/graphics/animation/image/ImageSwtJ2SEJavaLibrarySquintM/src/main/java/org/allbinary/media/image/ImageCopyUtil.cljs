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

(ns ImageCopyUtil (:require-macros [JR]))

(JR/register 'ImageCopyUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageCopyUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :gameFeatureFactory nil)
  (JR/fdefault this :features nil)
  (JR/fdefault this :openGLFeatureFactory nil)
  (JR/fdefault this :openGLUtil nil)
  (JR/fdefault this :openGLESImageExclusionUtil nil)
  (JR/fdefault this :NO_COPY nil)
  (JR/fdefault this :UNABLE nil)
  (JR/fdefault this :INFORMATION nil)
  (JR/fdefault this :LEADERBOARD nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :gameFeatureFactory (JR/scall 'GameFeatureFactory :jm_getInstance_0))
    (JR/fset this :features (JR/scall 'Features :jm_getInstance_0))
    (JR/fset this :openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
    (JR/fset this :openGLUtil (JR/scall 'OpenGLUtil :jm_getInstance_0))
    (JR/fset this :openGLESImageExclusionUtil (JR/scall 'OpenGLESImageExclusionUtil :jm_getInstance_0))
    (JR/fset this :NO_COPY "SWT should not copy images after initial loading as the alpha is not honored")
    (JR/fset this :UNABLE "Unable to scale image without dimensions")
    (JR/fset this :INFORMATION "about_")
    (JR/fset this :LEADERBOARD "leaderboard")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageCopyUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageCopyUtil)] (jinit_0 o) o))

    
(defn jm_createImageForRotation_1 [this p_originalImage]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! nil)]
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :openGLFeatureFactory) :OPENGL))
            (do
            (vreset! l_image @l_originalImage)
            (vreset! l_image (JR/scall 'SwtOpenGLESImageBridge :jm_addImage_2 (JR/fget this :openGLUtil) @l_image))
            @l_image)
            (do
            (JR/invoke this :jm_createImage_1 @l_originalImage)))))
(JR/signature 'ImageCopyUtil :jm_createImageForRotation_1 "Ljavax/microedition/lcdui/Image;" 'jm_createImageForRotation_1)

    
(defn jm_createImage_1 [this p_originalImage]
  (let [ l_originalImage (volatile! p_originalImage) l_originalImage2 (volatile! nil) l_openGLESImage (volatile! nil) l_image (volatile! nil) l_originalImmutableImage (volatile! nil) l_originalMutableImage (volatile! nil)](JR/method
        (if (not (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :gameFeatureFactory) :POST_IMAGE_LOADING_MODIFICATION)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_COPY) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/jreturn @l_originalImage)))
        (vreset! l_originalImage2 @l_originalImage)
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :openGLFeatureFactory) :OPENGL))
            (do
            (if (>= (JR/invoke @l_originalImage :jm_getType_0) (JR/sget 'OpenGLESImage "TYPE"))
                (do
                (vreset! l_openGLESImage (JR/scall 'SwtOpenGLESImageBridge :jm_getOpenGLESImage_1 @l_originalImage))
                (vreset! l_originalImage2 (JR/scall 'SwtOpenGLESImageBridge :jm_getBitmapImage_1 @l_openGLESImage))))))
        (vreset! l_image nil)
        (if (JR/invoke @l_originalImage2 :jm_isMutable_0)
            (do
            (vreset! l_originalMutableImage @l_originalImage2)
            (vreset! l_image (SwtMutableImage/jnew_1 (JR/scall 'SwtDeviceComponent :jm_createImage_1 (JR/invoke (JR/fget @l_originalMutableImage :image) :jm_getImageData_0)))))
            (do
            (vreset! l_originalImmutableImage @l_originalImage2)
            (vreset! l_image (SwtMutableImage/jnew_1 (JR/scall 'SwtDeviceComponent :jm_createImage_1 (JR/invoke (JR/fget @l_originalImmutableImage :image) :jm_getImageData_0))))))
        (vreset! l_image (JR/scall 'SwtOpenGLESImageBridge :jm_addImage_2 (JR/fget this :openGLUtil) @l_image))
        @l_image)))
(JR/signature 'ImageCopyUtil :jm_createImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_createImage_1)

    
(defn jm_createImageWH_4 [this p_originalImage p_width p_height p_mutable]
  (let [ l_originalImage (volatile! p_originalImage) l_width (volatile! p_width) l_height (volatile! p_height) l_mutable (volatile! p_mutable) l_originalImage2 (volatile! nil) l_openGLESImage (volatile! nil) l_image (volatile! nil) l_originalImmutableImage (volatile! nil) l_imageData2 (volatile! nil) l_imageData (volatile! nil) l_originalMutableImage (volatile! nil)](JR/method
        (vreset! l_originalImage2 @l_originalImage)
        (if (not (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :gameFeatureFactory) :POST_IMAGE_LOADING_MODIFICATION)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_COPY) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/jreturn @l_originalImage)))
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :openGLFeatureFactory) :OPENGL))
            (do
            (if (JR/scall 'SwtOpenGLESImageBridge :jm_isCustomScaling_2 (JR/fget this :openGLESImageExclusionUtil) @l_originalImage)
                (do
                (JR/jreturn (JR/invoke this :jm_createImage2_4 @l_originalImage @l_width @l_height @l_mutable))))
            (if (>= (JR/invoke @l_originalImage :jm_getType_0) (JR/sget 'OpenGLESImage "TYPE"))
                (do
                (vreset! l_openGLESImage (JR/scall 'SwtOpenGLESImageBridge :jm_getOpenGLESImage_1 @l_originalImage))
                (vreset! l_originalImage2 (JR/scall 'SwtOpenGLESImageBridge :jm_getBitmapImage_1 @l_openGLESImage))))))
        (vreset! l_image nil)
        (if (and (JR/invoke @l_originalImage2 :jm_isMutable_0) @l_mutable)
            (do
            (vreset! l_originalMutableImage @l_originalImage2)
            (if (some? (JR/invoke @l_originalMutableImage :jm_getImage_0))
                (do
                (vreset! l_imageData2 (JR/invoke (JR/fget @l_originalMutableImage :image) :jm_getImageData_0))
                (vreset! l_imageData (JR/invoke @l_imageData2 :jm_scaledTo_2 @l_width @l_height))
                (vreset! l_image (SwtMutableImage/jnew_1 (JR/scall 'SwtDeviceComponent :jm_createImage_1 @l_imageData))))
                (do
                (vreset! l_image (SwtMutableImage/jnew_2 (JR/invoke @l_originalMutableImage :jm_getName_0) (PostLoadSwtMutableImageProcessor/jnew_1 @l_originalMutableImage))))))
            (do
            (vreset! l_originalImmutableImage @l_originalImage2)
            (if (some? (JR/invoke @l_originalImmutableImage :jm_getImage_0))
                (do
                (vreset! l_imageData2 (JR/invoke (JR/fget @l_originalImmutableImage :image) :jm_getImageData_0))
                (if (and (> @l_width 0) (> @l_height 0))
                    (do
                    (vreset! l_imageData (JR/invoke @l_imageData2 :jm_scaledTo_2 @l_width @l_height))
                    (vreset! l_image (SwtImmutableImage/jnew_2 (JR/invoke @l_originalImage :jm_getName_0) (JR/scall 'SwtDeviceComponent :jm_createImage_1 @l_imageData))))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :UNABLE) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
                    (vreset! l_image (SwtImmutableImage/jnew_2 (JR/invoke @l_originalImmutableImage :jm_getName_0) (PostLoadSwtImmutableImageProcessor/jnew_1 @l_originalImmutableImage))))))
                (do
                (vreset! l_image (SwtImmutableImage/jnew_2 (JR/invoke @l_originalImmutableImage :jm_getName_0) (PostLoadSwtImmutableImageProcessor/jnew_1 @l_originalImmutableImage)))))))
        (vreset! l_image (JR/scall 'SwtOpenGLESImageBridge :jm_addImage_2 (JR/fget this :openGLUtil) @l_image))
        @l_image)))
(JR/signature 'ImageCopyUtil :jm_createImageWH_4 "Ljavax/microedition/lcdui/Image;IIZ" 'jm_createImageWH_4)

    
(defn jm_createImage2_4 [this p_originalImage p_width p_height p_mutable]
  (let [ l_originalImage (volatile! p_originalImage) l_width (volatile! p_width) l_height (volatile! p_height) l_mutable (volatile! p_mutable) l_originalImage2 (volatile! nil) l_image (volatile! nil) l_originalImmutableImage (volatile! nil) l_imageData2 (volatile! nil) l_imageData (volatile! nil) l_originalMutableImage (volatile! nil) l_displayInfoSingleton (volatile! nil) l_openGLESImage (volatile! nil) l_openGLESImageProperties (volatile! nil) l_openGLESDeviceImageTranslate (volatile! nil) l_openGLWidth (volatile! nil) l_openGLHeight (volatile! nil)](JR/method
        (vreset! l_originalImage2 @l_originalImage)
        (if (not (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :gameFeatureFactory) :POST_IMAGE_LOADING_MODIFICATION)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_COPY) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/jreturn @l_originalImage)))
        (vreset! l_image nil)
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :openGLFeatureFactory) :OPENGL))
            (do
            (vreset! l_displayInfoSingleton (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
            (if (>= (JR/invoke @l_originalImage :jm_getType_0) (JR/sget 'OpenGLESImage "TYPE"))
                (do
                (vreset! l_openGLESImage (JR/scall 'SwtOpenGLESImageBridge :jm_getOpenGLESImage_1 @l_originalImage))
                (vreset! l_openGLESImageProperties (JR/fget @l_openGLESImage :openGLESImageProperties))
                (vreset! l_openGLWidth (JR/invoke (JR/fget @l_openGLESImage :openGLBitmap) :jm_getWidth_0))
                (vreset! l_openGLHeight (JR/invoke (JR/fget @l_openGLESImage :openGLBitmap) :jm_getHeight_0))
                (JR/fset @l_openGLESImageProperties :scaleX2 (/ (double (JR/f32 @l_width)) (JR/f32 @l_openGLWidth)))
                (JR/fset @l_openGLESImageProperties :scaleX (JR/fget @l_openGLESImageProperties :scaleX2))
                (JR/fset @l_openGLESImageProperties :scaleY2 (/ (double (JR/f32 @l_height)) (JR/f32 @l_openGLHeight)))
                (JR/fset @l_openGLESImageProperties :scaleY (JR/fget @l_openGLESImageProperties :scaleY2))
                (JR/fset @l_openGLESImageProperties :scaleX (* (JR/fget @l_openGLESImageProperties :scaleX) 0.75))
                (JR/fset @l_openGLESImageProperties :scaleY (* (JR/fget @l_openGLESImageProperties :scaleY) 0.75))
                (if (not (== (rem (JR/invoke @l_originalImage :jm_getHeight_0) 2) 0))
                    (do
                    (JR/fset @l_openGLESImageProperties :scaleX2 (JR/add (JR/fget @l_openGLESImageProperties :scaleX2) (/ (double 1.0) (JR/f32 @l_openGLWidth))))
                    (JR/fset @l_openGLESImageProperties :scaleY2 (JR/add (JR/fget @l_openGLESImageProperties :scaleY2) (/ (double 1.0) (JR/f32 @l_openGLHeight))))))
                (vreset! l_image (JR/scall 'SwtOpenGLESImageBridge :jm_asImage_1 @l_openGLESImage)))
                (do
                (vreset! l_image @l_originalImage)
                (vreset! l_openGLESImage (JR/scall 'SwtOpenGLESImageBridge :jm_getOpenGLESImage_1 (JR/scall 'SwtOpenGLESImageBridge :jm_addImage_2 (JR/fget this :openGLUtil) @l_image)))
                (vreset! l_openGLESImageProperties (JR/fget @l_openGLESImage :openGLESImageProperties))
                (JR/fset @l_openGLESImageProperties :scaleX2 (/ (double (JR/f32 @l_width)) (JR/f32 (JR/invoke @l_openGLESImage :jm_getWidth_0))))
                (JR/fset @l_openGLESImageProperties :scaleX (JR/fget @l_openGLESImageProperties :scaleX2))
                (JR/fset @l_openGLESImageProperties :scaleY2 (/ (double (JR/f32 @l_height)) (JR/f32 (JR/invoke @l_openGLESImage :jm_getHeight_0))))
                (JR/fset @l_openGLESImageProperties :scaleY (JR/fget @l_openGLESImageProperties :scaleY2))
                (if (JR/invoke (JR/invoke @l_image :jm_getName_0) :jm_startsWith_1 (JR/fget this :INFORMATION))
                    (do
                    (JR/fset @l_openGLESImage :openGLESImageTranslate (OpenGLESDeviceImageTranslate/jnew_0))
                    (vreset! l_openGLESDeviceImageTranslate (JR/fget @l_openGLESImage :openGLESImageTranslate))
                    (JR/fset @l_openGLESDeviceImageTranslate :translateX (/ (double (/ (double (JR/f32 (JR/invoke @l_displayInfoSingleton :jm_getLastWidth_0))) 1.4)) (JR/fget @l_openGLESImageProperties :scaleX)))
                    (JR/fset @l_openGLESDeviceImageTranslate :translateY (/ (double (JR/f32 (JR/idiv (JR/invoke @l_displayInfoSingleton :jm_getLastHeight_0) 4))) (JR/fget @l_openGLESImageProperties :scaleY)))
                    (JR/fset @l_openGLESImageProperties :scaleX (* (JR/fget @l_openGLESImageProperties :scaleX) 0.25))
                    (JR/fset @l_openGLESImageProperties :scaleY (* (JR/fget @l_openGLESImageProperties :scaleY) 0.25)))
                    (do
                    (JR/fset @l_openGLESImageProperties :scaleX (* (JR/fget @l_openGLESImageProperties :scaleX) 0.75))
                    (JR/fset @l_openGLESImageProperties :scaleY (* (JR/fget @l_openGLESImageProperties :scaleY) 0.75))
                    (if (JR/invoke (JR/invoke @l_image :jm_getName_0) :jm_startsWith_1 (JR/fget this :LEADERBOARD))
                        (do
                        (JR/fset @l_openGLESImage :openGLESImageTranslate (OpenGLESDeviceImageTranslate/jnew_0))
                        (vreset! l_openGLESDeviceImageTranslate (JR/fget @l_openGLESImage :openGLESImageTranslate))
                        (JR/fset @l_openGLESDeviceImageTranslate :translateX (/ (double (JR/f32 (JR/idiv (int (JR/unchecked-negate (JR/c2i (JR/invoke @l_displayInfoSingleton :jm_getLastWidth_0)))) 40))) (JR/fget @l_openGLESImageProperties :scaleX)))))
                    (if (JR/invoke (JR/invoke @l_image :jm_getName_0) :jm_startsWith_1 (JR/fget this :LEADERBOARD))
                        (do
                        nil)
                        (do
                        (JR/fset @l_openGLESImageProperties :scaleX 1.0)
                        (JR/fset @l_openGLESImageProperties :scaleY 1.0)))))
                (vreset! l_image (JR/scall 'SwtOpenGLESImageBridge :jm_asImage_1 @l_openGLESImage)))))
            (do
            (if (and (JR/invoke @l_originalImage2 :jm_isMutable_0) @l_mutable)
                (do
                (vreset! l_originalMutableImage @l_originalImage2)
                (if (some? (JR/invoke @l_originalMutableImage :jm_getImage_0))
                    (do
                    (vreset! l_imageData2 (JR/invoke (JR/fget @l_originalMutableImage :image) :jm_getImageData_0))
                    (vreset! l_imageData (JR/invoke @l_imageData2 :jm_scaledTo_2 @l_width @l_height))
                    (vreset! l_image (SwtMutableImage/jnew_1 (JR/scall 'SwtDeviceComponent :jm_createImage_1 @l_imageData))))
                    (do
                    (vreset! l_image (SwtMutableImage/jnew_2 (JR/invoke @l_originalMutableImage :jm_getName_0) (PostLoadSwtMutableImageProcessor/jnew_1 @l_originalMutableImage))))))
                (do
                (vreset! l_originalImmutableImage @l_originalImage2)
                (if (some? (JR/invoke @l_originalImmutableImage :jm_getImage_0))
                    (do
                    (vreset! l_imageData2 (JR/invoke (JR/fget @l_originalImmutableImage :image) :jm_getImageData_0))
                    (vreset! l_imageData (JR/invoke @l_imageData2 :jm_scaledTo_2 @l_width @l_height))
                    (vreset! l_image (SwtImmutableImage/jnew_2 (JR/invoke @l_originalImage :jm_getName_0) (JR/scall 'SwtDeviceComponent :jm_createImage_1 @l_imageData))))
                    (do
                    (vreset! l_image (SwtImmutableImage/jnew_2 (JR/invoke @l_originalImmutableImage :jm_getName_0) (PostLoadSwtImmutableImageProcessor/jnew_1 @l_originalImmutableImage)))))))
            (vreset! l_image (JR/scall 'SwtOpenGLESImageBridge :jm_addImage_2 (JR/fget this :openGLUtil) @l_image))))
        @l_image)))
(JR/signature 'ImageCopyUtil :jm_createImage2_4 "Ljavax/microedition/lcdui/Image;IIZ" 'jm_createImage2_4)

    
(defn jm_createImageScale_3 [this p_originalImage p_canvasScale p_resize]
  (let [ l_originalImage (volatile! p_originalImage) l_canvasScale (volatile! p_canvasScale) l_resize (volatile! p_resize) l_newWidth (volatile! nil) l_newHeight (volatile! nil) l_image (volatile! nil) l_originalImmutableImage (volatile! nil) l_originalImageData (volatile! nil) l_halfWidthDelta (volatile! nil) l_halfHeightDelta (volatile! nil) l_originalPixelArray (volatile! nil) l_newPixelArray (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_i (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil) l_mutableImage2 (volatile! nil)](JR/method
        (if (not (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :gameFeatureFactory) :POST_IMAGE_LOADING_MODIFICATION)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_COPY) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/jreturn @l_originalImage)))
        (vreset! l_newWidth (JR/d2i (* (JR/f32 (JR/invoke @l_originalImage :jm_getWidth_0)) @l_canvasScale)))
        (vreset! l_newHeight (JR/d2i (* (JR/f32 (JR/invoke @l_originalImage :jm_getHeight_0)) @l_canvasScale)))
        (if @l_resize
            (do
            (if (< @l_newWidth @l_newHeight)
                (do
                (vreset! l_newWidth @l_newHeight)))
            (if (< @l_newHeight @l_newWidth)
                (do
                (vreset! l_newHeight @l_newWidth)))))
        (vreset! l_image (JR/invoke this :jm_createImageWH_4 @l_originalImage @l_newWidth @l_newHeight true))
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_originalImageData (JR/invoke (JR/invoke @l_originalImage :jm_getImage_0) :jm_getImageData_0))
            (vreset! l_mutableImage2 @l_image)
            (vreset! l_halfWidthDelta (JR/idiv (int (JR/unchecked-subtract @l_newWidth (JR/invoke @l_originalImage :jm_getWidth_0))) 2))
            (vreset! l_halfHeightDelta (JR/idiv (int (JR/unchecked-subtract @l_newHeight (JR/invoke @l_originalImage :jm_getHeight_0))) 2))
            (vreset! l_originalPixelArray (JR/anew "INT" 1 (JR/imul (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0))))
            (vreset! l_newPixelArray (JR/anew "INT" 1 (JR/imul (JR/invoke @l_image :jm_getWidth_0) (JR/invoke @l_image :jm_getHeight_0))))
            (vreset! l_width (JR/invoke @l_originalImage :jm_getWidth_0))
            (vreset! l_height (JR/invoke @l_originalImage :jm_getHeight_0))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_height) (do (JR/vinc l_i 1 :int false))
                (JR/invoke @l_originalImageData :jm_getPixels_5 0 @l_i @l_width @l_originalPixelArray (JR/imul @l_i @l_width))))
            (do (vreset! l_index @l_halfWidthDelta)
                (JR/jfor false false (< @l_index @l_width) (do (JR/vinc l_index 1 :int false))
                (do (vreset! l_index2 @l_halfHeightDelta)
                    (JR/jfor false false (< @l_index2 @l_height) (do (JR/vinc l_index2 1 :int false))
                    (JR/aset* @l_newPixelArray (int (JR/unchecked-add @l_index (JR/imul @l_index2 @l_width))) (JR/aget* @l_originalPixelArray (int (JR/unchecked-add (int (JR/unchecked-subtract @l_index @l_halfWidthDelta)) (JR/imul (int (JR/unchecked-subtract @l_index2 @l_halfHeightDelta)) @l_width)))))))))
            (JR/invoke (JR/invoke (JR/invoke @l_mutableImage2 :jm_getImage_0) :jm_getImageData_0) :jm_setPixels_5 0 0 (JR/invoke @l_image :jm_getWidth_0) @l_newPixelArray 0)
            @l_image)
            (do
            (vreset! l_originalImmutableImage @l_image)
            (vreset! l_originalImageData (JR/invoke (JR/invoke @l_originalImage :jm_getImage_0) :jm_getImageData_0))
            (vreset! l_halfWidthDelta (JR/idiv (int (JR/unchecked-subtract @l_newWidth (JR/invoke @l_originalImage :jm_getWidth_0))) 2))
            (vreset! l_halfHeightDelta (JR/idiv (int (JR/unchecked-subtract @l_newHeight (JR/invoke @l_originalImage :jm_getHeight_0))) 2))
            (vreset! l_originalPixelArray (JR/anew "INT" 1 (JR/imul (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0))))
            (vreset! l_newPixelArray (JR/anew "INT" 1 (JR/imul (JR/invoke @l_image :jm_getWidth_0) (JR/invoke @l_image :jm_getHeight_0))))
            (vreset! l_width (JR/invoke @l_originalImage :jm_getWidth_0))
            (vreset! l_height (JR/invoke @l_originalImage :jm_getHeight_0))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_height) (do (JR/vinc l_i 1 :int false))
                (JR/invoke @l_originalImageData :jm_getPixels_5 0 @l_i @l_width @l_originalPixelArray (JR/imul @l_i @l_width))))
            (do (vreset! l_index @l_halfWidthDelta)
                (JR/jfor false false (< @l_index @l_width) (do (JR/vinc l_index 1 :int false))
                (do (vreset! l_index2 @l_halfHeightDelta)
                    (JR/jfor false false (< @l_index2 @l_height) (do (JR/vinc l_index2 1 :int false))
                    (JR/aset* @l_newPixelArray (int (JR/unchecked-add @l_index (JR/imul @l_index2 @l_width))) (JR/aget* @l_originalPixelArray (int (JR/unchecked-add (int (JR/unchecked-subtract @l_index @l_halfWidthDelta)) (JR/imul (int (JR/unchecked-subtract @l_index2 @l_halfHeightDelta)) @l_width)))))))))
            (JR/invoke (JR/invoke (JR/invoke @l_originalImmutableImage :jm_getImage_0) :jm_getImageData_0) :jm_setPixels_5 0 0 (JR/invoke @l_image :jm_getWidth_0) @l_newPixelArray 0)
            @l_image)))))
(JR/signature 'ImageCopyUtil :jm_createImageScale_3 "Ljavax/microedition/lcdui/Image;FZ" 'jm_createImageScale_3)



