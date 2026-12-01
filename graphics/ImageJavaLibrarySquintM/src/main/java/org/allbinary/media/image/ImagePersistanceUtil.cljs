;; 
;; To change this license header, choose License Headers in Project Properties. 
;; To change this template file, choose Tools | Templates 
;; and open the template in the editor.  
;; Generated Code Do Not Modify
;; package org.allbinary.media.image

(ns ImagePersistanceUtil (:require-macros [JR]))

(JR/register 'ImagePersistanceUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImagePersistanceUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ImagePersistanceUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImagePersistanceUtil/jstatic_instance)))

    
(defn jm_saveWithBatik_2 [this p_file p_bufferedImage]
  (let [ l_file (volatile! p_file) l_bufferedImage (volatile! p_bufferedImage) l_batikPNGImageWriter (volatile! nil) l_fileOutputStream (volatile! nil)]
        (vreset! l_batikPNGImageWriter (PNGImageWriter/jnew_0))
        (vreset! l_fileOutputStream (JR/scall 'AbFileOutputStream :jm_createFromAbFile_1 @l_file))
        (try (do
            (JR/invoke @l_batikPNGImageWriter :jm_writeImage_2 @l_bufferedImage @l_fileOutputStream))
            (finally
            (JR/invoke @l_fileOutputStream :jm_flush_0)
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_fileOutputStream)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Wrote Image: ") (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0))) this (JR/fget (JR/fget this :commonStrings) :SAVE))))
(JR/signature 'ImagePersistanceUtil :jm_saveWithBatik_2 "Lorg/allbinary/logic/io/file/AbFile;Ljava/awt/image/BufferedImage;" 'jm_saveWithBatik_2)

    
(defn jm_saveWithImageIO_2_oLjava_lang_String_Ljava_awt_image_BufferedImage_ [this p_filePath p_bufferedImage]
  (let [ l_filePath (volatile! p_filePath) l_bufferedImage (volatile! p_bufferedImage)]
        (JR/invoke this :jm_saveWithImageIO_2 (JR/jvm-new java.io.File @l_filePath) @l_bufferedImage)))
(JR/signature 'ImagePersistanceUtil :jm_saveWithImageIO_2 "Ljava/lang/String;Ljava/awt/image/BufferedImage;" 'jm_saveWithImageIO_2_oLjava_lang_String_Ljava_awt_image_BufferedImage_)

(declare jm_saveWithImageIO_2_oLjava_lang_String_Ljava_awt_image_BufferedImage_ jm_saveWithImageIO_2_oLjava_io_File_Ljava_awt_image_BufferedImage_)
(defn jm_saveWithImageIO_2 [& jargs]
  (JR/overload "jm_saveWithImageIO_2" [["Ljava/lang/String;Ljava/awt/image/BufferedImage;" jm_saveWithImageIO_2_oLjava_lang_String_Ljava_awt_image_BufferedImage_]["Ljava/io/File;Ljava/awt/image/BufferedImage;" jm_saveWithImageIO_2_oLjava_io_File_Ljava_awt_image_BufferedImage_]] (rest jargs) jargs))

    
(defn jm_saveWithImageIO_2_oLjava_io_File_Ljava_awt_image_BufferedImage_ [this p_file p_bufferedImage]
  (let [ l_file (volatile! p_file) l_bufferedImage (volatile! p_bufferedImage) l_writer (volatile! nil) l_ios (volatile! nil) l_e (volatile! nil) l_e2 (volatile! nil) l_iter (volatile! nil) l_iwp (volatile! nil)](JR/method
        (vreset! l_writer nil)
        (vreset! l_ios nil)
        (try (do
            (vreset! l_iter (javax.imageio.ImageIO/getImageWritersByFormatName "jpeg"))
            (if (not (JR/invoke @l_iter :jm_hasNext_0))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Unable to save image to jpeg file type." this (JR/fget (JR/fget this :commonStrings) :SAVE))
                (JR/jreturn)))
            (vreset! l_writer (JR/invoke @l_iter :jm_next_0))
            (vreset! l_ios (javax.imageio.ImageIO/createImageOutputStream @l_file))
            (JR/invoke @l_writer :jm_setOutput_1 @l_ios)
            (vreset! l_iwp (JR/invoke @l_writer :jm_getDefaultWriteParam_0))
            (JR/invoke @l_iwp :jm_setCompressionMode_1 javax.imageio.ImageWriteParam/MODE_EXPLICIT)
            (JR/invoke @l_iwp :jm_setCompressionQuality_1 0.95)
            (JR/invoke @l_writer :jm_write_3 nil (JR/jvm-new javax.imageio.IIOImage @l_bufferedImage nil nil) @l_iwp)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Wrote Image: ") (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0))) this (JR/fget (JR/fget this :commonStrings) :SAVE)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :SAVE) @l_e)) :else (throw jt))))
            (finally
            (try (do
                (if (some? @l_ios)
                    (do
                    (JR/invoke @l_ios :jm_flush_0)
                    (try (do
                        (if (some? @l_ios)
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_ios) @l_ios (JR/fget (JR/fget this :commonStrings) :CLOSE))
                            (JR/invoke @l_ios :jm_close_0))))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) @l_ios (JR/fget (JR/fget this :commonStrings) :CLOSE) @l_e)) :else (throw jt)))))))
                (if (some? @l_writer)
                    (do
                    (JR/invoke @l_writer :jm_dispose_0))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.io.IOException) (do (vreset! l_e2 je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :SAVE) @l_e2)) :else (throw jt))))))))))
(JR/signature 'ImagePersistanceUtil :jm_saveWithImageIO_2 "Ljava/io/File;Ljava/awt/image/BufferedImage;" 'jm_saveWithImageIO_2_oLjava_io_File_Ljava_awt_image_BufferedImage_)



