;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2026 AllBinary 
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
;; package org.allbinary.graphics.font.resource

;; Draws the text of an SWT program without OpenGL with a font file from the resources of the program. 
(ns SwtResourceFont (:require-macros [JR]))

(JR/register 'SwtResourceFont nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SwtResourceFont/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :INSTALL nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :INSTALL "install")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SwtResourceFont/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SwtResourceFont)] (jinit_0 o) o))

    
(defn jm_install_2 [this p_name p_resource]
  (let [ l_name p_name l_resource p_resource l_path (volatile! nil) l_loaded (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_path (JR/invoke (SwtResourceFont/jm_getFile_1 this l_resource) :jm_getPath_0))
            (vreset! l_loaded (JR/afrom "BOOLEAN" 1 [false]))
            (JR/scall 'SwtDeviceComponent :jm_syncExec_1 (let [ jthis (JR/anon java.lang.Runnable this {
                :jm_run_0 (fn [jthis] (let []
                    (JR/aset* @l_loaded 0 (JR/invoke (JR/scall 'Display :jm_getCurrent_0) :jm_loadFont_1 @l_path))))} [])] jthis))
            (if (not (JR/aget* @l_loaded 0))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception @l_path))))
            (JR/scall 'SwtFontManager :jm_setFaceName_1 l_name)
            (JR/invoke (JR/invoke (JR/scall 'DeviceFactory :jm_getDevice_0) :jm_getFontManager_0) :jm_init_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :EXCEPTION) this (JR/fget this :INSTALL) @l_e)) :else (throw jt)))))))
(JR/signature 'SwtResourceFont :jm_install_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_install_2)

    
(defn jm_getFile_1 [this p_resource]
  (let [ l_resource p_resource l_outputStream (volatile! nil) l_inputStream (volatile! nil) l_buffer (volatile! nil) l_size (volatile! nil) l_fontAsBytes (volatile! nil) l_file (volatile! nil) l_fileOutputStream (volatile! nil)]
        (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
        (vreset! l_inputStream (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getResourceAsStream_1 l_resource))
        (try (do
            (vreset! l_buffer (JR/anew "BYTE" 1 8192))
            (vreset! l_size (JR/invoke @l_inputStream :jm_read_1 @l_buffer))
            (JR/jwhile false false (> @l_size 0)
                (JR/invoke @l_outputStream :jm_write_3 @l_buffer 0 @l_size)
                (vreset! l_size (JR/invoke @l_inputStream :jm_read_1 @l_buffer))))
            (finally
            (JR/invoke @l_inputStream :jm_close_0)))
        (vreset! l_fontAsBytes (JR/invoke @l_outputStream :jm_toByteArray_0))
        (vreset! l_file (JR/jvm-new java.io.File (java.lang.System/getProperty "java.io.tmpdir") (str (JR/s (str (JR/s "allbinary_") (JR/s (JR/invoke l_resource :jm_substring_1 1)))) (JR/s ".ttf"))))
        (if (not (== (JR/invoke @l_file :jm_length_0) (JR/alen @l_fontAsBytes)))
            (do
            (vreset! l_fileOutputStream (JR/jvm-new java.io.FileOutputStream @l_file))
            (try (do
                (JR/invoke @l_fileOutputStream :jm_write_1 @l_fontAsBytes))
                (finally
                (JR/invoke @l_fileOutputStream :jm_close_0)))))
        @l_file))
(JR/signature 'SwtResourceFont :jm_getFile_1 "Ljava/lang/String;" 'jm_getFile_1)



