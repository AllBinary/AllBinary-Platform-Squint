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
;; package org.allbinary.logic.visual.transform.template.customizer.widgets.logo

(ns LogoImageFileUtil (:require-macros [JR]))

(JR/register 'LogoImageFileUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :directory nil)
  (JR/fdefault this :fileName nil)
  (JR/fdefault this :imageFileAbPath nil)
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_imageAbPath p_imageFile]
  (let [ l_imageAbPath (volatile! p_imageAbPath) l_imageFile (volatile! p_imageFile)]
    nil (jinitfields this)
        (JR/fset this :fileName @l_imageFile)
        (JR/fset this :imageFileAbPath @l_imageAbPath))
  this)

(defn jnew_2 [p_imageAbPath p_imageFile ]
  (let [o (JR/alloc 'LogoImageFileUtil)] (jinit_2 o p_imageAbPath p_imageFile) o))

    
(defn jm_saveFiles_1 [this p_fileItem]
  (let [ l_fileItem (volatile! p_fileItem) l_originalImageFile (volatile! nil)]
        (if (nil? (JR/fget this :fileName))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Image File Name Was Null"))))
        (if (not (JR/invoke (JR/fget this :directory) :jm_create_1 (JR/fget this :imageFileAbPath)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Unable to save file to non creatable directory"))))
        (vreset! l_originalImageFile (JR/scall 'AbFile :jm_createAbFile_1 (str (JR/s (JR/to-string-of (JR/fget this :imageFileAbPath))) (JR/s (JR/fget this :fileName)))))
        (JR/invoke @l_originalImageFile :jm_createNewFile_0)
        (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_write_2 (JR/jvm-new java.io.ByteArrayInputStream (JR/invoke @l_fileItem :jm_get_0)) @l_originalImageFile)))
(JR/signature 'LogoImageFileUtil :jm_saveFiles_1 "Lorg/apache/commons/fileupload/FileItem;" 'jm_saveFiles_1)



