package app.oengus.adapter.rest.dto.validation.country;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import net.oengus.isocodes.IsoCodesFactory;
import net.oengus.isocodes.Optimisation;

@RequiredArgsConstructor
public class CountryCodeConstraintValidator implements ConstraintValidator<ValidCountryCode, String> {
    private boolean nullable = true;

    private final IsoCodesFactory isoCodes;

    @Override
    public void initialize(ValidCountryCode constraintAnnotation) {
        this.nullable = constraintAnnotation.nullable();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (this.nullable && (value == null || value.isBlank())) {
            return true;
        }

        if (value.contains("-")) {
            final var subDivision = this.isoCodes.getSubdivisions(Optimisation.IO).getByCode(value);

            return subDivision != null;
        }

        final var countryDb = this.isoCodes.getCountries();

        return countryDb.getByAlpha2(value) != null || countryDb.getByAlpha3(value) != null;
    }
}
