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
;; package org.allbinary.image.opengles

;;OpenGLESSWTJOGLImageJavaLibrary
(ns OpenGLESImage (:require-macros [JR]))

(JR/register 'OpenGLESImage 'Image '[OpenGLSurfaceChangedInterface])

(def jsv_NULL_OPENGL_IMAGE (atom nil))
(def jsv_texture2dList (atom nil))
(def jsv_TYPE (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_OPENGL_IMAGE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_OPENGL_IMAGE)
(defn jstatic_set_NULL_OPENGL_IMAGE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_OPENGL_IMAGE v))
(defn jstatic_texture2dList [] (JR/ensure-init jclinit-state jclinit) @jsv_texture2dList)
(defn jstatic_set_texture2dList [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_texture2dList v))
(defn jstatic_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE)
(defn jstatic_set_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_OPENGL_IMAGE (OpenGLESImage/jnew_3 (JR/sget 'NullImage "NULL_IMAGE") (JR/sget 'PlatformBitmapBaseFactory "NULL_PLATFORM_BITMAP_BASE_FACTORY") (JR/sget 'PlatformTextureBaseFactory "NULL_PLATFORM_TEXTURE_BASE_FACTORY")))
    (reset! jsv_texture2dList (BasicArrayListD/jnew_0))
    (reset! jsv_TYPE 4)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :textureFactory nil)
  (JR/fdefault this :openGLBitmap nil)
  (JR/fdefault this :imageProcessor nil)
  (JR/fdefault this :openGLESImageTranslate nil)
  (JR/fdefault this :openGLESImageProperties nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :imageProcessor (JR/scall 'OpenGLESImageProcessor :jm_getInstance_0))
    (JR/fset this :openGLESImageTranslate (JR/scall 'OpenGLESImageTranslate :jm_getInstance_0))
    (JR/fset this :openGLESImageProperties (OpenGLESImageProperties/jnew_0))
  this)

    
(defn jinit_3 [this p_image p_bitmapFactory p_textureFactory]
  (let [ l_image (volatile! p_image) l_bitmapFactory (volatile! p_bitmapFactory) l_textureFactory (volatile! p_textureFactory)]
        (Image/jinit_2 this (JR/invoke @l_image :jm_getName_0) (JR/sget 'PostLoadImageProcessor "NULL_POST_LOAD_IMAGE_PROCESSOR")) (jinitfields this)
        (JR/fset this :openGLBitmap (JR/invoke @l_bitmapFactory :jm_createBitmap_1 @l_image))
        (JR/fset this :textureFactory @l_textureFactory)
        (JR/invoke (JR/scall 'OpenGLImageCacheFactory :jm_getInstance_0) :jm_init_1 this)
        (JR/fset this :platformImage (JR/scall 'OpenGLESPostLoadPlatformImage :jm_getInstance_0)))
  this)

(defn jnew_3 [p_image p_bitmapFactory p_textureFactory ]
  (let [o (JR/alloc 'OpenGLESImage)] (jinit_3 o p_image p_bitmapFactory p_textureFactory) o))

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/i32 (* (JR/invoke (JR/fget this :openGLBitmap) :jm_getHeight_0) (JR/fget (JR/fget this :openGLESImageProperties) :scaleY2)))))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/i32 (* (JR/invoke (JR/fget this :openGLBitmap) :jm_getWidth_0) (JR/fget (JR/fget this :openGLESImageProperties) :scaleX2)))))

    
(defn jm_set_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))
(JR/signature 'OpenGLESImage :jm_set_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_set_1)

    
(defn jm_initTexture_1 [this p_gl]
  (let [ l_gl (volatile! p_gl) l_textures (volatile! nil)](JR/method
        (if (not (JR/invoke (OpenGLESImage/jstatic_texture2dList) :jm_contains_1 this))
            (do
            (JR/invoke (OpenGLESImage/jstatic_texture2dList) :jm_add_1 this)
            (vreset! l_textures (JR/anew "INT" 1 1))
            (JR/invoke @l_gl :jm_glEnable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
            (if (not (== (JR/fget (JR/fget this :openGLESImageProperties) :textureID) (int (JR/unchecked-negate (JR/c2i 1)))))
                (do
                (JR/aset* @l_textures 0 (JR/fget (JR/fget this :openGLESImageProperties) :textureID))
                (JR/invoke @l_gl :jm_glDeleteTextures_3 1 @l_textures 0)))
            (JR/invoke @l_gl :jm_glGenTextures_3 1 @l_textures 0)
            (JR/fset (JR/fget this :openGLESImageProperties) :textureID (JR/aget* @l_textures 0))
            (JR/invoke @l_gl :jm_glBindTexture_2 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/fget (JR/fget this :openGLESImageProperties) :textureID))
            (JR/invoke @l_gl :jm_glTexParameterf_3 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/sget 'GL10 "GL_TEXTURE_MIN_FILTER") (JR/sget 'GL10 "GL_NEAREST"))
            (JR/invoke @l_gl :jm_glTexParameterf_3 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/sget 'GL10 "GL_TEXTURE_WRAP_S") (JR/sget 'GL10 "GL_CLAMP_TO_EDGE"))
            (JR/invoke @l_gl :jm_glTexParameterf_3 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/sget 'GL10 "GL_TEXTURE_WRAP_T") (JR/sget 'GL10 "GL_CLAMP_TO_EDGE"))
            (JR/jreturn true)))
        false)))
(JR/signature 'OpenGLESImage :jm_initTexture_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_initTexture_1)

    
(defn jm_drawRegion_9 [this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_viewHeight (volatile! p_viewHeight) l_x_src (volatile! p_x_src) l_y_src (volatile! p_y_src) l_width (volatile! p_width) l_height (volatile! p_height) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        nil))
(JR/signature 'OpenGLESImage :jm_drawRegion_9 "Ljavax/microedition/khronos/opengles/GL10;IFFFFIII" 'jm_drawRegion_9)

    
(defn jm_draw_4 [this p_gl p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        nil))
(JR/signature 'OpenGLESImage :jm_draw_4 "Ljavax/microedition/khronos/opengles/GL10;III" 'jm_draw_4)

    
(defn jm_getType_0 [this]
  (let []
        (OpenGLESImage/jstatic_TYPE)))

    
(defn jm_toString_0 [this]
  (let [ l_graphicsStrings (volatile! nil)]
        (vreset! l_graphicsStrings (JR/scall 'GraphicsStrings :jm_getInstance_0))
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke this :jm_getName_0)) :jm_append_1 (JR/invoke-super 'Image this :jm_toString_0)) :jm_append_1 (JR/fget @l_graphicsStrings :OPACITY)) :jm_appendfloat_1 (JR/fget (JR/fget this :openGLESImageProperties) :alphaf)))))



