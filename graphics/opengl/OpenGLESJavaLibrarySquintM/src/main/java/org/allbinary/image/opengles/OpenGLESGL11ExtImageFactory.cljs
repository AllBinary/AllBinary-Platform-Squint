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

(ns OpenGLESGL11ExtImageFactory (:require-macros [JR]))

(JR/register 'OpenGLESGL11ExtImageFactory 'OpenGLImageFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (OpenGLImageFactory/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLESGL11ExtImageFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [this p_image p_bitmapFactory p_textureFactory]
  (let [ l_image (volatile! p_image) l_bitmapFactory (volatile! p_bitmapFactory) l_textureFactory (volatile! p_textureFactory)]
        (OpenGLESGL11ExtImage/jnew_3 @l_image @l_bitmapFactory @l_textureFactory)))
(JR/signature 'OpenGLESGL11ExtImageFactory :jm_getInstance_3 "Ljavax/microedition/lcdui/Image;Lorg/allbinary/platform/graphics/PlatformBitmapBaseFactory;Lorg/allbinary/platform/opengles/PlatformTextureBaseFactory;" 'jm_getInstance_3)



