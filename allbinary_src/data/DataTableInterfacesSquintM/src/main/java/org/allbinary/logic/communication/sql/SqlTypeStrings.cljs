;; Generated Code Do Not Modify
;; package org.allbinary.logic.communication.sql

(ns SqlTypeStrings (:require-macros [JR]))

(JR/register 'SqlTypeStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SqlTypeStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :CHAR_COLUMN nil)
  (JR/fdefault this :INT_COLUMN nil)
  (JR/fdefault this :MAX_SIZE nil)
  (JR/fdefault this :SIXTY_SIZE nil)
  (JR/fdefault this :NOT_NULL nil)
  (JR/fdefault this :ONE_SIZE nil)
  (JR/fdefault this :TWO_SIZE nil)
  (JR/fdefault this :THREE_SIZE nil)
  (JR/fdefault this :SIX_SIZE nil)
  (JR/fdefault this :ELEVEN_SIZE nil)
  (JR/fdefault this :TWELVE_SIZE nil)
  (JR/fdefault this :ONE_KB_CHAR_COLUMN nil)
  (JR/fdefault this :MAX_CHAR_COLUMN nil)
  (JR/fdefault this :MAX_CHAR_COLUMN_NOT_NULL nil)
  (JR/fdefault this :SIXTY_CHAR_COLUMN_NOT_NULL nil)
  (JR/fdefault this :ONE_CHAR_COLUMN_NOT_NULL nil)
  (JR/fdefault this :SIX_CHAR_COLUMN_NOT_NULL nil)
  (JR/fdefault this :TWELVE_CHAR_COLUMN_NOT_NULL nil)
  (JR/fdefault this :TWO_INT_NOT_NULL nil)
  (JR/fdefault this :THREE_INT_NOT_NULL nil)
  (JR/fdefault this :FOUR_INT_NOT_NULL nil)
  (JR/fdefault this :MAX_INT_NOT_NULL nil)
  (JR/fdefault this :MAX_INT_UNSIGNED nil)
  (JR/fdefault this :MAX_INT_UNSIGNED_NOT_NULL nil)
  (JR/fdefault this :MAX_BIG_INT_NOT_NULL nil)
  (JR/fdefault this :MAX_BIG_INT_UNSIGNED nil)
  (JR/fdefault this :MAX_BIG_INT_UNSIGNED_NOT_NULL nil)
  (JR/fdefault this :MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL nil)
  (JR/fdefault this :LONG_BLOB nil)
  (JR/fdefault this :BLOB nil)
  (JR/fdefault this :BLOB_NOT_NULL nil)
    (JR/fset this :CHAR_COLUMN "VARCHAR")
    (JR/fset this :INT_COLUMN "VARCHAR")
    (JR/fset this :MAX_SIZE "(255)")
    (JR/fset this :SIXTY_SIZE "(60)")
    (JR/fset this :NOT_NULL "NOT NULL")
    (JR/fset this :ONE_SIZE "(1)")
    (JR/fset this :TWO_SIZE "(2)")
    (JR/fset this :THREE_SIZE "(3)")
    (JR/fset this :SIX_SIZE "(6)")
    (JR/fset this :ELEVEN_SIZE "(11)")
    (JR/fset this :TWELVE_SIZE "(12)")
    (JR/fset this :ONE_KB_CHAR_COLUMN (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :CHAR_COLUMN)) :jm_append_1 "(1024)") :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))))
    (JR/fset this :MAX_CHAR_COLUMN (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :CHAR_COLUMN)) :jm_append_1 (JR/fget this :MAX_SIZE)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))))
    (JR/fset this :MAX_CHAR_COLUMN_NOT_NULL (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :CHAR_COLUMN)) :jm_append_1 (JR/fget this :MAX_SIZE)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))))
    (JR/fset this :SIXTY_CHAR_COLUMN_NOT_NULL (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :CHAR_COLUMN)) :jm_append_1 (JR/fget this :SIXTY_SIZE)) :jm_append_1 (JR/fget this :NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))))
    (JR/fset this :ONE_CHAR_COLUMN_NOT_NULL (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :CHAR_COLUMN)) :jm_append_1 (JR/fget this :ONE_SIZE)) :jm_append_1 (JR/fget this :NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))))
    (JR/fset this :SIX_CHAR_COLUMN_NOT_NULL (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :CHAR_COLUMN)) :jm_append_1 (JR/fget this :SIX_SIZE)) :jm_append_1 (JR/fget this :NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))))
    (JR/fset this :TWELVE_CHAR_COLUMN_NOT_NULL (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/fget this :CHAR_COLUMN)) :jm_append_1 (JR/fget this :TWELVE_SIZE)) :jm_append_1 (JR/fget this :NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP))))
    (JR/fset this :TWO_INT_NOT_NULL " INT(2) NOT NULL, ")
    (JR/fset this :THREE_INT_NOT_NULL " INT(3) NOT NULL, ")
    (JR/fset this :FOUR_INT_NOT_NULL " INT(4) NOT NULL, ")
    (JR/fset this :MAX_INT_NOT_NULL " INT(11) NOT NULL, ")
    (JR/fset this :MAX_INT_UNSIGNED " INT(11) UNSIGNED, ")
    (JR/fset this :MAX_INT_UNSIGNED_NOT_NULL " INT(11) UNSIGNED NOT NULL, ")
    (JR/fset this :MAX_BIG_INT_NOT_NULL " BIGINT(19) NOT NULL, ")
    (JR/fset this :MAX_BIG_INT_UNSIGNED " BIGINT(19) UNSIGNED, ")
    (JR/fset this :MAX_BIG_INT_UNSIGNED_NOT_NULL " BIGINT(19) UNSIGNED NOT NULL, ")
    (JR/fset this :MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL " BIGINT(19) UNSIGNED AUTO_INCREMENT NOT NULL,")
    (JR/fset this :LONG_BLOB " LONGBLOB, ")
    (JR/fset this :BLOB " BLOB, ")
    (JR/fset this :BLOB_NOT_NULL " BLOB NOT NULL, ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SqlTypeStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SqlTypeStrings/jstatic_instance)))



