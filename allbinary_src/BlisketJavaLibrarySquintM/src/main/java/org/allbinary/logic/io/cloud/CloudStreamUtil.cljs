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

(ns CloudStreamUtil (:require-macros [JR]))

(JR/register 'CloudStreamUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CloudStreamUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CloudStreamUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CloudStreamUtil/jstatic_instance)))

    
(defn jm_getFile_1 [this p_file]
  (let [ l_file (volatile! p_file) l_inputStream (volatile! nil) l_available (volatile! nil)]
        (vreset! l_inputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_file))
        (vreset! l_available (JR/invoke @l_inputStream :jm_available_0))
        (if (> @l_available 0)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Cloud File Bytes: ") (JR/s @l_available)) this "processRequest()")))))
        @l_inputStream))
(JR/signature 'CloudStreamUtil :jm_getFile_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_getFile_1)

    
(defn jm_getFileAnyWhere_1 [this p_file]
  (let [ l_file (volatile! p_file) l_inputStream (volatile! nil) l_available (volatile! nil)]
        (vreset! l_inputStream (AbFileLocalInputStream/jnew_1 @l_file))
        (vreset! l_available (JR/invoke @l_inputStream :jm_available_0))
        (if (> @l_available 0)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Local File Bytes: ") (JR/s @l_available)) this "processRequest()"))))
            (do
            (vreset! l_inputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_file))
            (vreset! l_available (JR/invoke @l_inputStream :jm_available_0))
            (if (> @l_available 0)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Cloud File Bytes: ") (JR/s @l_available)) this "processRequest()")))))))
        @l_inputStream))
(JR/signature 'CloudStreamUtil :jm_getFileAnyWhere_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_getFileAnyWhere_1)

    
(defn jm_getFileLocal_1 [this p_file]
  (let [ l_file (volatile! p_file) l_inputStream (volatile! nil) l_available (volatile! nil)]
        (vreset! l_inputStream (AbFileLocalInputStream/jnew_1 @l_file))
        (vreset! l_available (JR/invoke @l_inputStream :jm_available_0))
        (if (> @l_available 0)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Local File Bytes: ") (JR/s @l_available)) this "processRequest()")))))
        @l_inputStream))
(JR/signature 'CloudStreamUtil :jm_getFileLocal_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_getFileLocal_1)



