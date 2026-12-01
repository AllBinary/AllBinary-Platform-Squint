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
;; package org.allbinary.logic.io

(ns AbFileOutputStream (:require-macros [JR]))

(JR/register 'AbFileOutputStream 'java.io.OutputStream '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :fileOutputStream nil)
  this)

    
(defn jm_createFromAbFile_1 [p_file]
  (let [this nil l_file (volatile! p_file)]
        (AbFileOutputStream/jnew_1 (JR/jvm-new java.io.FileOutputStream (JR/scall 'AbFileNativeUtil :jm_get_1 @l_file)))))

    
(defn jm_createFromAbFileAppend_2 [p_file p_append]
  (let [this nil l_file (volatile! p_file) l_append (volatile! p_append)]
        (AbFileOutputStream/jnew_1 (JR/jvm-new java.io.FileOutputStream (JR/invoke @l_file :jm_getPath_0)))))

    
(defn jm_createFromFilePath_1 [p_name]
  (let [this nil l_name (volatile! p_name)]
        (AbFileOutputStream/jnew_1 (JR/jvm-new java.io.FileOutputStream @l_name))))

    
(defn jm_createFromFilePathAppend_2 [p_name p_append]
  (let [this nil l_name (volatile! p_name) l_append (volatile! p_append)]
        (AbFileOutputStream/jnew_1 (JR/jvm-new java.io.FileOutputStream @l_name))))

    
(defn jinit_1 [this p_fileOutputStream]
  (let [ l_fileOutputStream (volatile! p_fileOutputStream)]
    (JR/jsuper-init this 'java.io.OutputStream []) (jinitfields this)
        (JR/fset this :fileOutputStream @l_fileOutputStream))
  this)

(defn jnew_1 [p_fileOutputStream ]
  (let [o (JR/alloc 'AbFileOutputStream)] (jinit_1 o p_fileOutputStream) o))

    
(defn jm_close_0 [this]
  (let []
        (JR/invoke (JR/fget this :fileOutputStream) :jm_close_0)))

    
(defn jm_getChannel_0 [this]
  (let []
        (JR/invoke (JR/fget this :fileOutputStream) :jm_getChannel_0)))

    
(defn jm_write_1_oAB [this p_buffer]
  (let [ l_buffer (volatile! p_buffer)]
        (JR/invoke (JR/fget this :fileOutputStream) :jm_write_1 @l_buffer)))
(JR/signature 'AbFileOutputStream :jm_write_1 "[B" 'jm_write_1_oAB)

(declare jm_write_1_oAB jm_write_1_oI)
(defn jm_write_1 [& jargs]
  (JR/overload "jm_write_1" [["[B" jm_write_1_oAB]["I" jm_write_1_oI]] (rest jargs) jargs))

    
(defn jm_write_3 [this p_buffer p_offset p_count]
  (let [ l_buffer (volatile! p_buffer) l_offset (volatile! p_offset) l_count (volatile! p_count)]
        (JR/invoke (JR/fget this :fileOutputStream) :jm_write_3 @l_buffer @l_offset @l_count)))
(JR/signature 'AbFileOutputStream :jm_write_3 "[BII" 'jm_write_3)

    
(defn jm_write_1_oI [this p_b]
  (let [ l_b (volatile! p_b)]
        (JR/invoke (JR/fget this :fileOutputStream) :jm_write_1 @l_b)))
(JR/signature 'AbFileOutputStream :jm_write_1 "I" 'jm_write_1_oI)



