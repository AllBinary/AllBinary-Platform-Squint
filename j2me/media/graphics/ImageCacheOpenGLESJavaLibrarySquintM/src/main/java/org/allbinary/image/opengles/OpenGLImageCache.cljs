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

;;ImageCacheOpenGLESJavaLibrary
(ns OpenGLImageCache (:require-macros [JR]))

(JR/register 'OpenGLImageCache 'ImageCache '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageCache nil)
  (JR/fdefault this :preResourceImageUtil nil)
  (JR/fdefault this :gl nil)
  (JR/fdefault this :lock nil)
  (JR/fdefault this :list nil)
  (JR/fdefault this :renderer nil)
    (JR/fset this :imageCache (JR/scall 'ImageCacheFactory :jm_getInstance_0))
    (JR/fset this :preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
    (JR/fset this :gl (JR/sget 'NullGL10 "NULL_GL10"))
    (JR/fset this :lock (SynchObject/jnew_0))
    (JR/fset this :list (BasicArrayListD/jnew_0))
    (JR/fset this :renderer (AllBinaryRendererBase3/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (ImageCache/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLImageCache)] (jinit_0 o) o))

    
(defn jm_addListener_1 [this p_renderer]
  (let [ l_renderer (volatile! p_renderer)]
        (JR/fset this :renderer @l_renderer)))
(JR/signature 'OpenGLImageCache :jm_addListener_1 "Ljava/lang/Object;" 'jm_addListener_1)

    
(defn jm_update_1 [this p_gl]
  (let [ l_gl (volatile! p_gl) l_openGLESImage (volatile! nil) l_index (volatile! nil)]
        (JR/fset this :gl @l_gl)
        (JR/locking (JR/fget this :lock)
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :list) :jm_size_0) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_openGLESImage (JR/aget* (JR/fget (JR/fget this :list) :objectArray) @l_index))
                (if (not (JR/eq @l_openGLESImage (JR/sget 'OpenGLESImage "NULL_OPENGL_IMAGE")))
                    (do
                    (JR/invoke @l_openGLESImage :jm_set_1 @l_gl))))))))
(JR/signature 'OpenGLImageCache :jm_update_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_update_1)

    
(defn jm_createImage_3 [this p_caller p_width p_height]
  (let [ l_caller (volatile! p_caller) l_width (volatile! p_width) l_height (volatile! p_height) l_textureSize (volatile! nil) l_image2 (volatile! nil) l_image (volatile! nil)]
        (vreset! l_textureSize @l_width)
        (if (> @l_height @l_width)
            (do
            (vreset! l_textureSize @l_height)))
        (JR/jwhile false false (not (== (rem @l_textureSize 4) 0))
            (JR/vinc l_textureSize 1 :int false))
        (vreset! l_width @l_textureSize)
        (vreset! l_height @l_textureSize)
        (vreset! l_image2 (JR/invoke (JR/fget this :imageCache) :jm_get_3 @l_caller @l_width @l_height))
        (vreset! l_image (JR/invoke (JR/fget this :preResourceImageUtil) :jm_encapsulate_1 @l_image2))
        (JR/locking (JR/fget this :lock)
            (if (not (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE")))
                (do
                (JR/invoke (JR/fget this :list) :jm_add_1 @l_image))))
        @l_image))
(JR/signature 'OpenGLImageCache :jm_createImage_3 "Ljava/lang/String;II" 'jm_createImage_3)

    
(defn jm_createImageFromInputStream_2 [this p_key p_inputStream]
  (let [ l_key (volatile! p_key) l_inputStream (volatile! p_inputStream) l_cachedImage (volatile! nil) l_image (volatile! nil)]
        (vreset! l_cachedImage (JR/invoke (JR/fget this :imageCache) :jm_getWithKey_1 @l_key))
        (vreset! l_image (JR/invoke (JR/fget this :preResourceImageUtil) :jm_encapsulate_1 @l_cachedImage))
        (JR/locking (JR/fget this :lock)
            (if (not (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE")))
                (do
                (JR/invoke (JR/fget this :list) :jm_add_1 @l_image))))
        @l_image))
(JR/signature 'OpenGLImageCache :jm_createImageFromInputStream_2 "Ljava/lang/Object;Ljava/io/InputStream;" 'jm_createImageFromInputStream_2)

    
(defn jm_getGlP_0 [this]
  (let []
        (JR/fget this :gl)))

    
(defn jm_init_1 [this p_image]
  (let [ l_image (volatile! p_image) l_e (volatile! nil)]
        (try (do
            (JR/locking (JR/fget this :lock)
                (if (JR/invoke (JR/fget this :list) :jm_contains_1 @l_image)
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
                (JR/invoke (JR/fget this :list) :jm_add_1 @l_image))
            (JR/invoke (JR/fget this :renderer) :jm_add_1 @l_image))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e)) :else (throw jt)))))))
(JR/signature 'OpenGLImageCache :jm_init_1 "Ljavax/microedition/lcdui/Image;" 'jm_init_1)



