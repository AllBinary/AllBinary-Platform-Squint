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
;; package org.allbinary.logic.communication.http.file.upload

(ns AbFileItem (:require-macros [JR]))

(JR/register 'AbFileItem nil '[FileItem])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :fieldName nil)
  (JR/fdefault this :byteArray nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_name p_fieldName p_byteArray]
  (let [ l_name (volatile! p_name) l_fieldName (volatile! p_fieldName) l_byteArray (volatile! p_byteArray)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :fieldName @l_fieldName)
        (JR/fset this :byteArray @l_byteArray))
  this)

(defn jnew_3 [p_name p_fieldName p_byteArray ]
  (let [o (JR/alloc 'AbFileItem)] (jinit_3 o p_name p_fieldName p_byteArray) o))

    
(defn jm_getInputStream_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.io.IOException (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))

    
(defn jm_getContentType_0 [this]
  (let []
        nil))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_isInMemory_0 [this]
  (let []
        true))

    
(defn jm_getSize_0 [this]
  (let []
        (JR/alen (JR/fget this :byteArray))))

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :byteArray)))

    
(defn jm_getString_1 [this p_encoding]
  (let [ l_encoding (volatile! p_encoding)]
        (JR/new-string (JR/fget this :byteArray) @l_encoding)))
(JR/signature 'AbFileItem :jm_getString_1 "Ljava/lang/String;" 'jm_getString_1)

    
(defn jm_getString_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke (JR/scall 'FileItemUtil :jm_getInstance_0) :jm_getString_1 (JR/fget this :byteArray))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getString" @l_e)))
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))) :else (throw jt))))))))

    
(defn jm_write_1_oLjava_io_File_ [this p_file]
  (let [ l_file (volatile! p_file)]
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))
(JR/signature 'AbFileItem :jm_write_1 "Ljava/io/File;" 'jm_write_1_oLjava_io_File_)

(declare jm_write_1_oLjava_io_File_ jm_write_1_oLorg_allbinary_logic_io_file_AbFile_)
(defn jm_write_1 [& jargs]
  (JR/overload "jm_write_1" [["Ljava/io/File;" jm_write_1_oLjava_io_File_]["Lorg/allbinary/logic/io/file/AbFile;" jm_write_1_oLorg_allbinary_logic_io_file_AbFile_]] (rest jargs) jargs))

    
(defn jm_write_1_oLorg_allbinary_logic_io_file_AbFile_ [this p_file]
  (let [ l_file (volatile! p_file)]
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))
(JR/signature 'AbFileItem :jm_write_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_write_1_oLorg_allbinary_logic_io_file_AbFile_)

    
(defn jm_delete_0 [this]
  (let []
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED) "delete()")))

    
(defn jm_getFieldName_0 [this]
  (let []
        (JR/fget this :fieldName)))

    
(defn jm_setFieldName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :fieldName @l_name)))
(JR/signature 'AbFileItem :jm_setFieldName_1 "Ljava/lang/String;" 'jm_setFieldName_1)

    
(defn jm_isFormField_0 [this]
  (let []
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :fieldName))
            (do
            false)
            (do
            true))))

    
(defn jm_setFormField_1 [this p_state]
  (let [ l_state (volatile! p_state)]
        nil))
(JR/signature 'AbFileItem :jm_setFormField_1 "Z" 'jm_setFormField_1)

    
(defn jm_getOutputStream_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.io.IOException (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))

    
(defn jm_getHeaders_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))

    
(defn jm_setHeaders_1 [this p_fih]
  (let [ l_fih (volatile! p_fih)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))
(JR/signature 'AbFileItem :jm_setHeaders_1 "Lorg/apache/commons/fileupload/FileItemHeaders;" 'jm_setHeaders_1)



