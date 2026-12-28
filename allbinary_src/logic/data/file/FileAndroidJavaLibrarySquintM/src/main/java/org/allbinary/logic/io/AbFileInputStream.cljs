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

(ns AbFileInputStream (:require-macros [JR]))

(JR/register 'AbFileInputStream 'java.io.InputStream '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :fileInputStream nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
  this)

    
(defn jinit_1 [this p_fileInputStream]
  (let [ l_fileInputStream p_fileInputStream]
    (JR/jsuper-init this 'java.io.InputStream []) (jinitfields this)
        (JR/fset this :fileInputStream l_fileInputStream))
  this)

(defn jnew_1 [p_fileInputStream ]
  (let [o (JR/alloc 'AbFileInputStream)] (jinit_1 o p_fileInputStream) o))

    
(defn jm_mark_1 [this p_readlimit]
  (let [ l_readlimit p_readlimit]
        (JR/invoke (JR/fget this :fileInputStream) :jm_mark_1 l_readlimit)))
(JR/signature 'AbFileInputStream :jm_mark_1 "I" 'jm_mark_1)

    
(defn jm_markSupported_0 [this]
  (let []
        (JR/invoke (JR/fget this :fileInputStream) :jm_markSupported_0)))

    
(defn jm_reset_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :fileInputStream) :jm_reset_0))))

    
(defn jm_available_0 [this]
  (let []
        (JR/invoke (JR/fget this :fileInputStream) :jm_available_0)))

    
(defn jm_close_0 [this]
  (let []
        (JR/invoke (JR/fget this :fileInputStream) :jm_close_0)))

    
(defn jm_getChannel_0 [this]
  (let []
        (JR/invoke (JR/fget this :fileInputStream) :jm_getChannel_0)))

    
(defn jm_read_0 [this]
  (let []
        (JR/invoke (JR/fget this :fileInputStream) :jm_read_0)))

    
(defn jm_read_1 [this p_b]
  (let [ l_b p_b]
        (JR/invoke (JR/fget this :fileInputStream) :jm_read_1 l_b)))
(JR/signature 'AbFileInputStream :jm_read_1 "[B" 'jm_read_1)

    
(defn jm_read_3 [this p_buffer p_offset p_count]
  (let [ l_buffer p_buffer l_offset p_offset l_count p_count]
        (JR/invoke (JR/fget this :fileInputStream) :jm_read_3 l_buffer l_offset l_count)))
(JR/signature 'AbFileInputStream :jm_read_3 "[BII" 'jm_read_3)

    
(defn jm_skip_1 [this p_n]
  (let [ l_n p_n]
        (JR/invoke (JR/fget this :fileInputStream) :jm_skip_1 l_n)))
(JR/signature 'AbFileInputStream :jm_skip_1 "J" 'jm_skip_1)



