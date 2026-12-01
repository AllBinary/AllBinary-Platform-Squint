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
;; package org.allbinary.logic.io.file.filter

(ns VisitorFileFilter (:require-macros [JR]))

(JR/register 'VisitorFileFilter nil '[java.io.FileFilter])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :booleanVisitorInterface nil)
  this)

    
(defn jinit_1 [this p_booleanVisitorInterface]
  (let [ l_booleanVisitorInterface (volatile! p_booleanVisitorInterface)]
    nil (jinitfields this)
        (JR/fset this :booleanVisitorInterface @l_booleanVisitorInterface))
  this)

(defn jnew_1 [p_booleanVisitorInterface ]
  (let [o (JR/alloc 'VisitorFileFilter)] (jinit_1 o p_booleanVisitorInterface) o))

    
(defn jm_accept_1_oLjava_io_File_ [this p_file]
  (let [ l_file (volatile! p_file) l_abFile (volatile! nil) l_isFileAcceptable (volatile! nil)]
        (vreset! l_abFile (JR/scall 'FileWrapperUtil :jm_wrapFile_1 @l_file))
        (vreset! l_isFileAcceptable (JR/invoke (JR/invoke (JR/fget this :booleanVisitorInterface) :jm_visit_1 @l_abFile) :jm_booleanValue_0))
        (or @l_isFileAcceptable (JR/invoke @l_file :jm_isDirectory_0))))
(JR/signature 'VisitorFileFilter :jm_accept_1 "Ljava/io/File;" 'jm_accept_1_oLjava_io_File_)

(declare jm_accept_1_oLjava_io_File_ jm_accept_1_oLorg_allbinary_logic_io_file_AbFile_)
(defn jm_accept_1 [& jargs]
  (JR/overload "jm_accept_1" [["Ljava/io/File;" jm_accept_1_oLjava_io_File_]["Lorg/allbinary/logic/io/file/AbFile;" jm_accept_1_oLorg_allbinary_logic_io_file_AbFile_]] (rest jargs) jargs))

    
(defn jm_accept_1_oLorg_allbinary_logic_io_file_AbFile_ [this p_file]
  (let [ l_file (volatile! p_file) l_isFileAcceptable (volatile! nil)]
        (vreset! l_isFileAcceptable (JR/invoke (JR/invoke (JR/fget this :booleanVisitorInterface) :jm_visit_1 @l_file) :jm_booleanValue_0))
        (or @l_isFileAcceptable (JR/invoke @l_file :jm_isDirectory_0))))
(JR/signature 'VisitorFileFilter :jm_accept_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_accept_1_oLorg_allbinary_logic_io_file_AbFile_)



