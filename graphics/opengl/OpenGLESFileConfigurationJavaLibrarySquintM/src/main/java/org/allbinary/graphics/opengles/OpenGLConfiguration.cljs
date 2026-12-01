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
;; package org.allbinary.graphics.opengles

(ns OpenGLConfiguration (:require-macros [JR]))

(JR/register 'OpenGLConfiguration nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :FILE nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :tsUtil nil)
  (JR/fdefault this :opengl false)
  (JR/fdefault this :type nil)
  (JR/fdefault this :imageColor nil)
  (JR/fdefault this :color nil)
  (JR/fdefault this :versionSelector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :FILE "OpenGLConfiguration.dat")
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :tsUtil (JR/scall 'TsUtil :jm_getInstance_0))
    (JR/fset this :opengl false)
    (JR/fset this :type (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL_AS_GAME_THREAD))
    (JR/fset this :imageColor (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :IMAGE_COLOR_DEPTH_4444))
    (JR/fset this :color (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :IMAGE_COLOR_DEPTH_4444))
    (JR/fset this :versionSelector (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL_AUTO_SELECT))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (OpenGLConfiguration/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (OpenGLConfiguration/jstatic_set_instance (OpenGLConfiguration/jnew_0))))
        (OpenGLConfiguration/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (if (JR/invoke (JR/scall 'FileFactory :jm_getInstance_0) :jm_isFile_1 (JR/fget this :FILE))
                (do
                (JR/invoke this :jm_read_0))
                (do
                (JR/invoke this :jm_write_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)) :else (throw jt))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLConfiguration)] (jinit_0 o) o))

    
(defn jm_read_0 [this]
  (let [ l_openGLFeatureFactory (volatile! nil) l_fileInputStreamFactory (volatile! nil) l_fileInputStream (volatile! nil) l_dataInputStream (volatile! nil) l_openGLValue (volatile! nil) l_version (volatile! nil) l_type (volatile! nil) l_imageColor (volatile! nil) l_color (volatile! nil)]
        (vreset! l_openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
        (vreset! l_fileInputStreamFactory (JR/scall 'FileStreamFactory :jm_getInstance_0))
        (vreset! l_fileInputStream (JR/invoke @l_fileInputStreamFactory :jm_getFileInputStreamInstance_2 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget this :FILE)))
        (vreset! l_dataInputStream (JR/jvm-new java.io.DataInputStream @l_fileInputStream))
        (vreset! l_openGLValue (JR/invoke @l_dataInputStream :jm_readInt_0))
        (if (== @l_openGLValue 0)
            (do
            (JR/invoke this :jm_setOpenGL_1 false))
            (if (== @l_openGLValue 1)
            (do
            (JR/invoke this :jm_setOpenGL_1 true))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Invalid OpenGL Setting")))))
        (vreset! l_version (JR/invoke @l_dataInputStream :jm_readUTF_0))
        (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_version (JR/invoke (JR/fget @l_openGLFeatureFactory :OPENGL_AUTO_SELECT) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setVersionSelector_1 (JR/fget @l_openGLFeatureFactory :OPENGL_AUTO_SELECT)))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_version (JR/invoke (JR/fget @l_openGLFeatureFactory :OPENGL_MINIMUM) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setVersionSelector_1 (JR/fget @l_openGLFeatureFactory :OPENGL_MINIMUM)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "OpenGLConfiguration: Error reading version selector: ") (JR/s @l_version)))))))
        (vreset! l_type (JR/invoke @l_dataInputStream :jm_readUTF_0))
        (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_type (JR/invoke (JR/fget @l_openGLFeatureFactory :OPENGL_AS_GAME_THREAD) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setType_1 (JR/fget @l_openGLFeatureFactory :OPENGL_AS_GAME_THREAD)))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_type (JR/invoke (JR/fget @l_openGLFeatureFactory :OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setType_1 (JR/fget @l_openGLFeatureFactory :OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "OpenGLConfiguration: Error reading image color")))))
        (vreset! l_imageColor (JR/invoke @l_dataInputStream :jm_readUTF_0))
        (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_imageColor (JR/invoke (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setImageColor_1 (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444)))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_imageColor (JR/invoke (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setImageColor_1 (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444)))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_imageColor (JR/invoke (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setImageColor_1 (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "OpenGLConfiguration: Error reading image color: ") (JR/s @l_imageColor))))))))
        (vreset! l_color (JR/invoke @l_dataInputStream :jm_readUTF_0))
        (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_color (JR/invoke (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_4444) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setColor_1 (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_4444)))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_color (JR/invoke (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_565) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setColor_1 (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_565)))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_color (JR/invoke (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_8888) :jm_getName_0)) 0)
            (do
            (JR/invoke this :jm_setColor_1 (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_8888)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "OpenGLConfiguration: Error reading color: ") (JR/s @l_color))))))))
        (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Read Configuration: ") (JR/s (JR/to-string-of this))) this "read")))

    
(defn jm_write_0 [this]
  (let [ l_closeable (volatile! nil) l_fileInputStreamFactory (volatile! nil) l_fileOutputStream (volatile! nil) l_dataOutputStream (volatile! nil) l_e (volatile! nil)]
        (vreset! l_closeable (JR/sget 'NullCloseable "NULL_CLOSEABLE"))
        (try (do
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Write Configuration: ") (JR/s (JR/to-string-of this))) this "write")
            (vreset! l_fileInputStreamFactory (JR/scall 'FileStreamFactory :jm_getInstance_0))
            (vreset! l_fileOutputStream (JR/invoke @l_fileInputStreamFactory :jm_getFileOutputStreamInstance_2 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget this :FILE)))
            (vreset! l_dataOutputStream (AbDataOutputStream/jnew_1 @l_fileOutputStream))
            (vreset! l_closeable @l_dataOutputStream)
            (if (JR/invoke this :jm_isOpenGL_0)
                (do
                (JR/invoke @l_dataOutputStream :jm_writeInt_1 1))
                (do
                (JR/invoke @l_dataOutputStream :jm_writeInt_1 0)))
            (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/invoke (JR/invoke this :jm_getVersionSelector_0) :jm_getName_0))
            (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/invoke (JR/invoke this :jm_getType_0) :jm_getName_0))
            (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/invoke (JR/invoke this :jm_getImageColor_0) :jm_getName_0))
            (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/invoke (JR/invoke this :jm_getColor_0) :jm_getName_0))
            (JR/invoke @l_dataOutputStream :jm_flush_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_closeable)))))

    
(defn jm_init_0 [this]
  (let [ l_features (volatile! nil) l_openGLFeatureFactory (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (if (JR/invoke (JR/scall 'ChangedGameFeatureListener :jm_getInstance_0) :jm_isChangedFeature_1 (JR/fget (JR/scall 'MainFeatureFactory :jm_getInstance_0) :STATIC))
            (do
            (vreset! l_openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
            (if (JR/invoke this :jm_isOpenGL_0)
                (do
                (if (or (or (JR/invoke @l_features :jm_isFeature_1 (JR/fget @l_openGLFeatureFactory :OPENGL_2D)) (JR/invoke @l_features :jm_isFeature_1 (JR/fget @l_openGLFeatureFactory :OPENGL_3D))) (JR/invoke @l_features :jm_isFeature_1 (JR/fget @l_openGLFeatureFactory :OPENGL_2D_AND_3D)))
                    (do
                    (if (not (JR/invoke @l_features :jm_isDefault_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL)))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Turning on OpenGL as Default" this (JR/fget (JR/fget this :commonStrings) :INIT))
                        (JR/invoke @l_features :jm_addDefault_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Using OpenGL Type Feature: ") (JR/s (JR/invoke this :jm_getType_0))) this (JR/fget (JR/fget this :commonStrings) :INIT))
                        (JR/invoke @l_features :jm_addDefault_1 (JR/invoke this :jm_getType_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Using OpenGL ImageColor Feature: ") (JR/s (JR/invoke this :jm_getImageColor_0))) this (JR/fget (JR/fget this :commonStrings) :INIT))
                        (JR/invoke @l_features :jm_addDefault_1 (JR/invoke this :jm_getImageColor_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Using OpenGL Color Feature: ") (JR/s (JR/invoke this :jm_getColor_0))) this (JR/fget (JR/fget this :commonStrings) :INIT))
                        (JR/invoke @l_features :jm_addDefault_1 (JR/invoke this :jm_getColor_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Using OpenGL Version Selector Feature: ") (JR/s (JR/invoke this :jm_getVersionSelector_0))) this (JR/fget (JR/fget this :commonStrings) :INIT))
                        (JR/invoke @l_features :jm_addDefault_1 (JR/invoke this :jm_getVersionSelector_0)))))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "OpenGL is enabled, but this game does not support OpenGL (Probably from installing with the same package name from a game that had OpenGL available)" this (JR/fget (JR/fget this :commonStrings) :INIT)))))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "OpenGL is Off" this (JR/fget (JR/fget this :commonStrings) :INIT)))))
            (do
            (if (and (JR/invoke this :jm_isOpenGL_0) (not (JR/invoke @l_features :jm_isDefault_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 "OpenGL is set but not Enabled since statics where not cleared (Reboot or Complete exit is Required)" this (JR/fget (JR/fget this :commonStrings) :INIT))))))
        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of this) this (JR/fget (JR/fget this :commonStrings) :INIT))))

    
(defn jm_update_2 [this p_gameFeature p_colorLocked]
  (let [ l_gameFeature (volatile! p_gameFeature) l_colorLocked (volatile! p_colorLocked) l_features (volatile! nil) l_openGLFeatureFactory (volatile! nil) l_modified (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
        (vreset! l_modified false)
        (if (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL))
            (do
            (if (JR/invoke @l_features :jm_isFeature_1 @l_gameFeature)
                (do
                (if (not (JR/invoke this :jm_isOpenGL_0))
                    (do
                    (JR/invoke this :jm_setOpenGL_1 true)
                    (vreset! l_modified true))))
                (do
                (if (JR/invoke this :jm_isOpenGL_0)
                    (do
                    (JR/invoke this :jm_setOpenGL_1 false)
                    (vreset! l_modified true)))))))
        (if (or (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS)) (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL_AS_GAME_THREAD)))
            (do
            (if (JR/invoke @l_features :jm_isFeature_1 @l_gameFeature)
                (do
                (if (not (JR/eq @l_gameFeature (JR/invoke this :jm_getType_0)))
                    (do
                    (JR/invoke this :jm_setType_1 @l_gameFeature)
                    (vreset! l_modified true)))))))
        (if (or (or (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444)) (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_565))) (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_8888)))
            (do
            (if (JR/invoke @l_features :jm_isFeature_1 @l_gameFeature)
                (do
                (if (not (JR/eq (JR/invoke this :jm_getImageColor_0) @l_gameFeature))
                    (do
                    (JR/invoke this :jm_setImageColor_1 @l_gameFeature)
                    (if @l_colorLocked
                        (do
                        (if (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_4444))
                            (do
                            (JR/invoke this :jm_setColor_1 (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_4444)))
                            (if (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_565))
                            (do
                            (JR/invoke this :jm_setColor_1 (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_565)))
                            (if (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :IMAGE_COLOR_DEPTH_8888))
                            (do
                            (JR/invoke this :jm_setColor_1 (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_8888))))))))
                    (vreset! l_modified true)))))))
        (if (or (or (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_4444)) (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_565))) (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL_COLOR_DEPTH_8888)))
            (do
            (if (JR/invoke @l_features :jm_isFeature_1 @l_gameFeature)
                (do
                (if (not (JR/eq (JR/invoke this :jm_getColor_0) @l_gameFeature))
                    (do
                    (JR/invoke this :jm_setColor_1 @l_gameFeature)
                    (vreset! l_modified true)))))))
        (if (or (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL_AUTO_SELECT)) (JR/eq @l_gameFeature (JR/fget @l_openGLFeatureFactory :OPENGL_MINIMUM)))
            (do
            (if (JR/invoke @l_features :jm_isFeature_1 @l_gameFeature)
                (do
                (JR/invoke this :jm_setVersionSelector_1 @l_gameFeature)))
            (vreset! l_modified true)))
        (if @l_modified
            (do
            (JR/invoke this :jm_write_0)))))
(JR/signature 'OpenGLConfiguration :jm_update_2 "Lorg/allbinary/game/configuration/feature/Feature;Z" 'jm_update_2)

    
(defn jm_setOpenGL_1 [this p_opengl]
  (let [ l_opengl (volatile! p_opengl)]
        (JR/fset this :opengl @l_opengl)))
(JR/signature 'OpenGLConfiguration :jm_setOpenGL_1 "Z" 'jm_setOpenGL_1)

    
(defn jm_isOpenGL_0 [this]
  (let []
        (JR/fget this :opengl)))

    
(defn jm_setImageColor_1 [this p_imageColor]
  (let [ l_imageColor (volatile! p_imageColor)]
        (JR/fset this :imageColor @l_imageColor)))
(JR/signature 'OpenGLConfiguration :jm_setImageColor_1 "Lorg/allbinary/graphics/opengles/OpenGLFeature;" 'jm_setImageColor_1)

    
(defn jm_getImageColor_0 [this]
  (let []
        (JR/fget this :imageColor)))

    
(defn jm_setColor_1 [this p_color]
  (let [ l_color (volatile! p_color)]
        (JR/fset this :color @l_color)))
(JR/signature 'OpenGLConfiguration :jm_setColor_1 "Lorg/allbinary/graphics/opengles/OpenGLFeature;" 'jm_setColor_1)

    
(defn jm_getColor_0 [this]
  (let []
        (JR/fget this :color)))

    
(defn jm_setVersionSelector_1 [this p_versionSelector]
  (let [ l_versionSelector (volatile! p_versionSelector)]
        (JR/fset this :versionSelector @l_versionSelector)))
(JR/signature 'OpenGLConfiguration :jm_setVersionSelector_1 "Lorg/allbinary/graphics/opengles/OpenGLFeature;" 'jm_setVersionSelector_1)

    
(defn jm_getVersionSelector_0 [this]
  (let []
        (JR/fget this :versionSelector)))

    
(defn jm_setType_1 [this p_type]
  (let [ l_type (volatile! p_type)]
        (JR/fset this :type @l_type)))
(JR/signature 'OpenGLConfiguration :jm_setType_1 "Lorg/allbinary/graphics/opengles/OpenGLFeature;" 'jm_setType_1)

    
(defn jm_getType_0 [this]
  (let []
        (JR/fget this :type)))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_stringUtil (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " isOpenGL: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isOpenGL_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " VersionSelector: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 (JR/invoke this :jm_getVersionSelector_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " Type: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 (JR/invoke this :jm_getType_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " Image Color: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 (JR/invoke this :jm_getImageColor_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " Color: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 (JR/invoke this :jm_getColor_0)))
        (JR/to-string-of @l_stringBuffer)))



